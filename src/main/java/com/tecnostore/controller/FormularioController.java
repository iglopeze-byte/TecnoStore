package com.tecnostore.controller;

import com.tecnostore.model.*;
import com.tecnostore.repository.ClienteRepository;
import com.tecnostore.repository.ProductoRepository;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class FormularioController {
    @FXML private Label lblTituloFormulario;
    @FXML private ComboBox<Cliente> cmbClienteExistente;
    @FXML private TextField txtRut, txtNombre, txtTelefono, txtCorreo;
    @FXML private TextField txtCodigo, txtMarca, txtModelo, txtPrecioBase, txtMesesGarantia;
    @FXML private ComboBox<String> cmbTipo, cmbTipoComputador, cmbConexion;
    @FXML private ComboBox<Integer> cmbRam, cmbAlmacenamiento;
    @FXML private ComboBox<EstadoProducto> cmbEstado;
    @FXML private CheckBox chk5g;
    @FXML private VBox panelComputador, panelSmartphone, panelAccesorio;

    private ProductoRepository productoRepo;
    private ClienteRepository clienteRepo;
    private ProductoElectronico productoEditando;
    private MainController mainController;

    @FXML
    public void initialize() {
        cmbTipo.getItems().addAll("Computador", "Smartphone", "Accesorio");
        cmbEstado.getItems().addAll(EstadoProducto.values());
        cmbRam.getItems().addAll(8, 16, 32, 64);
        cmbTipoComputador.getItems().addAll("Notebook", "Escritorio");
        cmbAlmacenamiento.getItems().addAll(64, 128, 256, 512);
        cmbConexion.getItems().addAll("Inalámbrico", "USB", "Bluetooth");

        cmbTipo.valueProperty().addListener((obs, oldVal, tipo) -> actualizarPanelesPorTipo(tipo));

        cmbClienteExistente.valueProperty().addListener((obs, oldVal, cli) -> {
            if (cli != null) {
                txtRut.setText(cli.getRut());
                txtNombre.setText(cli.getNombreCompleto());
                txtTelefono.setText(cli.getTelefono());
                txtCorreo.setText(cli.getCorreo());
                txtRut.setDisable(true);
            }
        });
    }

    private void actualizarPanelesPorTipo(String tipo) {
        panelComputador.setDisable(!"Computador".equals(tipo));
        panelSmartphone.setDisable(!"Smartphone".equals(tipo));
        panelAccesorio.setDisable(!"Accesorio".equals(tipo));
    }

    public void initData(ProductoRepository pRepo, ClienteRepository cRepo, ProductoElectronico editar, MainController main) {
        this.productoRepo = pRepo;
        this.clienteRepo = cRepo;
        this.productoEditando = editar;
        this.mainController = main;
        cmbClienteExistente.getItems().addAll(clienteRepo.obtenerTodos());

        if (editar == null) {
            cmbTipo.setValue("Computador");
            cmbEstado.setValue(EstadoProducto.REGISTRADO);
            cmbEstado.setDisable(true);
        } else {
            lblTituloFormulario.setText("Editar Producto: " + editar.getCodigoProducto());
            txtCodigo.setText(editar.getCodigoProducto());
            txtCodigo.setDisable(true);
            cmbTipo.setValue(editar.getTipoProducto());
            cmbTipo.setDisable(true);
            txtMarca.setText(editar.getMarca());
            txtModelo.setText(editar.getModelo());
            txtPrecioBase.setText(String.valueOf((int) editar.getPrecioBase()));
            cmbEstado.setValue(editar.getEstado());

            Cliente c = editar.getCliente();
            txtRut.setText(c.getRut());
            txtRut.setDisable(true);
            txtNombre.setText(c.getNombreCompleto());
            txtTelefono.setText(c.getTelefono());
            txtCorreo.setText(c.getCorreo());

            if (editar instanceof Computador comp) {
                cmbRam.setValue(comp.getRamGb());
                cmbTipoComputador.setValue(comp.getTipoComputador());
            } else if (editar instanceof Smartphone smart) {
                cmbAlmacenamiento.setValue(smart.getAlmacenamientoGb());
                chk5g.setSelected(smart.isTiene5g());
            } else if (editar instanceof Accesorio acc) {
                cmbConexion.setValue(acc.getTipoConexion());
                txtMesesGarantia.setText(String.valueOf(acc.getMesesGarantia()));
            }
        }
    }

    @FXML
    private void onLimpiarCliente() {
        cmbClienteExistente.setValue(null);
        txtRut.clear();
        txtRut.setDisable(false);
        txtNombre.clear();
        txtTelefono.clear();
        txtCorreo.clear();
    }

    @FXML
    private void onGuardar() {
        try {
            Cliente cliente = new Cliente(txtRut.getText(), txtNombre.getText(), txtTelefono.getText(), txtCorreo.getText());
            clienteRepo.registrarSiNoExiste(cliente);

            double precioBase = Double.parseDouble(txtPrecioBase.getText().trim());
            String tipo = cmbTipo.getValue();
            ProductoElectronico producto;

            if ("Computador".equals(tipo)) {
                if (cmbRam.getValue() == null || cmbTipoComputador.getValue() == null)
                    throw new ValidacionNegocioException("Complete RAM y formato del computador.");
                producto = new Computador(txtCodigo.getText(), txtMarca.getText(), txtModelo.getText(),
                        precioBase, cmbEstado.getValue(), cliente, cmbRam.getValue(), cmbTipoComputador.getValue());
            } else if ("Smartphone".equals(tipo)) {
                if (cmbAlmacenamiento.getValue() == null)
                    throw new ValidacionNegocioException("Seleccione el almacenamiento del smartphone.");
                producto = new Smartphone(txtCodigo.getText(), txtMarca.getText(), txtModelo.getText(),
                        precioBase, cmbEstado.getValue(), cliente, cmbAlmacenamiento.getValue(), chk5g.isSelected());
            } else {
                if (cmbConexion.getValue() == null || txtMesesGarantia.getText().isBlank())
                    throw new ValidacionNegocioException("Complete conexión y meses de garantía del accesorio.");
                int meses = Integer.parseInt(txtMesesGarantia.getText().trim());
                producto = new Accesorio(txtCodigo.getText(), txtMarca.getText(), txtModelo.getText(),
                        precioBase, cmbEstado.getValue(), cliente, cmbConexion.getValue(), meses);
            }

            if (productoEditando == null) {
                productoRepo.registrar(producto);
            } else {
                productoRepo.actualizar(producto);
            }

            mainController.refrescarTabla();
            cerrarVentana();
        } catch (NumberFormatException e) {
            mostrarError("Verifique que precio base y meses de garantía sean números válidos.");
        } catch (ValidacionNegocioException e) {
            mostrarError(e.getMessage());
        } catch (Exception e) {
            mostrarError("Error de base de datos: " + e.getMessage());
        }
    }

    @FXML
    private void onCancelar() { cerrarVentana(); }

    private void cerrarVentana() {
        ((Stage) txtCodigo.getScene().getWindow()).close();
    }

    private void mostrarError(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR, mensaje);
        alert.setTitle("Validación");
        alert.setHeaderText("Corrija los datos ingresados");
        alert.showAndWait();
    }
}
