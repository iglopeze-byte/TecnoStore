package com.tecnostore;

import com.tecnostore.controller.MainController;
import com.tecnostore.dao.ClienteDAOImpl;
import com.tecnostore.dao.ProductoDAOImpl;
import com.tecnostore.repository.ClienteRepository;
import com.tecnostore.repository.ProductoRepository;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

    public class App extends Application {
        @Override
        public void start(Stage primaryStage) throws Exception {
            // Inyección de dependencias: DAO concreto -> Repository -> Controlador
            ProductoRepository productoRepo = new ProductoRepository(new ProductoDAOImpl());
            ClienteRepository clienteRepo = new ClienteRepository(new ClienteDAOImpl());

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/tecnostore/view/MainView.fxml"));
            Parent root = loader.load();

            MainController controller = loader.getController();
            controller.initRepositorios(productoRepo, clienteRepo);

            primaryStage.setTitle("TecnoStore - Sistema de Gestión");
            primaryStage.setScene(new Scene(root));
            primaryStage.show();
        }

        public static void main(String[] args) {
            launch(args);
        }
    }