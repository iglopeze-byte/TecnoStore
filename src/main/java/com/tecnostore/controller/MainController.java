package com.tecnostore.controller;

import com.tecnostore.model.Garantizable;
import com.tecnostore.model.ProductoElectronico;
import com.tecnostore.repository.ClienteRepository;
import com.tecnostore.repository.ProductoRepository;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class MainController {
    @FXML private TableView<ProductoElectronico> tablaProductos;
    @FXML private TableColumn<ProductoElectronico, String> colCodigo;
    @FXML private TableColumn<ProductoElectronico, String> colTipo;
    @FXML private TableColumn<ProductoElectronico, String> colEquipo;
    @FXML private TableColumn<ProductoElectronico, String> colCliente;
    @FXML private TableColumn<ProductoElectronico, String> colEstado;
    @FXML private TableColumn<ProductoElectronico, String> colPrecioFinal;
    @FXML private TextField txtBuscar;

    private ProductoRepository productoRepo;
    private ClienteRepository clienteRepo;
    private ObservableList<ProductoElectronico> listaObservable;
    private FilteredList<ProductoElectronico> listaFiltrada;

    @FXML
    public void initialize() {
        colCodigo.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getCodigoProducto()));
        colTipo.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getTipoProducto()));
        colEquipo.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getMarca() + " " + d.getValue().getModelo()));
        colCliente.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getCliente().toString()));
        colEstado.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getEstado().getEtiqueta()));
        colPrecioFinal.setCellValueFactory(d -> new SimpleStringProperty(String.format("$%,.0f", d.getValue().calcularPrecioFinal())));
    }

    public void initRepositorios(ProductoRepository productoRepo, ClienteRepository clienteRepo) {
        this.productoRepo = productoRepo;
        this.clienteRepo = clienteRepo;
        refrescarTabla();

        txtBuscar.textProperty().addListener((obs, oldVal, newVal) -> {
            String filtro = (newVal == null) ? "" : newVal.toLowerCase().trim();
            listaFiltrada.setPredicate(p -> {
                if (filtro.isEmpty()) return true;
                return p.getCodigoProducto().toLowerCase().contains(filtro) ||
                        p.getCliente().getRut().toLowerCase().contains(filtro) ||
                        p.getCliente().getNombreCompleto().toLowerCase().contains(filtro);
            });
        });
    }

    public void refrescarTabla() {
        listaObservable = FXCollections.observableArrayList(productoRepo.obtenerTodos());
        listaFiltrada = new FilteredList<>(listaObservable, p -> true);
        tablaProductos.setItems(listaFiltrada);
    }

    @FXML
    private void onNuevo() {
        abrirFormulario(null);
    }

    @FXML
    private void onEditar() {
        ProductoElectronico seleccionado = tablaProductos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selección requerida", "Seleccione un producto de la tabla para editar.");
            return;
        }
        abrirFormulario(seleccionado);
    }

    @FXML
    private void onEliminar() {
        ProductoElectronico seleccionado = tablaProductos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selección requerida", "Seleccione un producto de la tabla para eliminar.");
            return;
        }
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "¿Está seguro de eliminar el producto " + seleccionado.getCodigoProducto() + "?",
                ButtonType.YES, ButtonType.NO);
        confirm.setTitle("Confirmar Eliminación");
        confirm.showAndWait().ifPresent(resp -> {
            if (resp == ButtonType.YES) {
                try {
                    productoRepo.eliminar(seleccionado);
                    refrescarTabla();
                } catch (Exception e) {
                    mostrarAlerta(Alert.AlertType.ERROR, "Error", e.getMessage());
                }
            }
        });
    }

    @FXML
    private void onVerPoliza() {
        ProductoElectronico seleccionado = tablaProductos.getSelectionModel().getSelectedItem();
        if (seleccionado instanceof Garantizable g) {
            mostrarAlerta(Alert.AlertType.INFORMATION, "Póliza de Garantía", g.generarPolizaGarantia());
        } else if (seleccionado != null) {
            mostrarAlerta(Alert.AlertType.INFORMATION, "Sin Póliza", "Los accesorios no emiten póliza técnica de garantía.");
        }
    }

    private void abrirFormulario(ProductoElectronico productoAEditar) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/tecnostore/view/FormularioView.fxml"));
            Parent root = loader.load();
            FormularioController ctrl = loader.getController();
            ctrl.initData(productoRepo, clienteRepo, productoAEditar, this);

            Stage stage = new Stage();
            stage.setTitle(productoAEditar == null ? "Nuevo Producto" : "Editar Producto");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(new Scene(root));
            stage.showAndWait();
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al abrir formulario", e.getMessage());
        }
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String msg) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}