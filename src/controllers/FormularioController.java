/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import models.Auto;
import models.Camioneta;
import models.Moto;
import models.Vehiculo;


public class FormularioController {

    @FXML
    private TextField txtPatente;

    @FXML
    private TextField txtMarca;

    @FXML
    private TextField txtModelo;

    @FXML
    private TextField txtHoras;

    @FXML
    private TextField txtPrecioHora;

    @FXML
    private TextField txtDatoExtra;

    @FXML
    private ChoiceBox<String> cbTipo;

    @FXML
    private Button btnAceptar;
    
    @FXML
    private Label lblDatoExtra;

    @FXML
    private Button btnCancelar;

    private Vehiculo vehiculo;
   

    @FXML
    public void initialize() {
        
        cbTipo.getItems().addAll("Auto", "Camioneta", "Moto");
        
        cbTipo.setValue("Auto");

        btnAceptar.setOnAction(e -> aceptar());
        btnCancelar.setOnAction(e -> cancelar());
    }
    
    @FXML
    public void onTipoCambiado() {
        
        actualizarEtiquetaDatoExtra(cbTipo.getValue());
        
        
    }

private void actualizarEtiquetaDatoExtra(String tipo) {
    switch (tipo) {
        case "Auto" -> lblDatoExtra.setText("Cantidad de puertas:");
        case "Camioneta" -> lblDatoExtra.setText("Capacidad de carga (kg):");
        case "Moto" -> lblDatoExtra.setText("Cilindrada (cc):");
        default -> lblDatoExtra.setText("Dato extra:");
    }
}

    public void setVehiculoOriginal(Vehiculo v) {
        
        this.vehiculo = v;
        
        this.txtPatente.setDisable(true); // lo bloquea
        if (v != null) 
        {
            txtPatente.setText(v.getPatente());
            txtMarca.setText(v.getMarca());
            txtModelo.setText(v.getModelo());
            txtHoras.setText(String.valueOf(v.getHoras()));
            txtPrecioHora.setText(String.valueOf(v.getPrecioHora()));

            if (v instanceof Auto auto) {
                cbTipo.setValue("Auto");
                txtDatoExtra.setText(String.valueOf(auto.getPuertas()));
            } else if (v instanceof Camioneta cam) {
                cbTipo.setValue("Camioneta");
                txtDatoExtra.setText(String.valueOf(cam.getCapacidadCarga()));
            } else if (v instanceof Moto moto) {
                cbTipo.setValue("Moto");
                txtDatoExtra.setText(String.valueOf(moto.getCilindrada()));
            }
        }
    }

    @FXML
    private void aceptar() {
        String patente = txtPatente.getText();
        String marca = txtMarca.getText();
        String modelo = txtModelo.getText();
        int horas = Integer.parseInt(txtHoras.getText());
        double precioHora = Double.parseDouble(txtPrecioHora.getText());
        String tipo = cbTipo.getValue();

    if (vehiculo != null) 
    {
    vehiculo.setMarca(marca);
    vehiculo.setModelo(modelo);
    vehiculo.setHoras(horas);
    vehiculo.setPrecioHora(precioHora);

        switch (tipo) {
            case "Auto" -> ((Auto) vehiculo).setPuertas(Integer.parseInt(txtDatoExtra.getText()));
            case "Camioneta" -> ((Camioneta) vehiculo).setCapacidadCarga(Double.parseDouble(txtDatoExtra.getText()));
            case "Moto" -> ((Moto) vehiculo).setCilindrada(Integer.parseInt(txtDatoExtra.getText()));
        }

    } else {
    // caso de alta
        switch (tipo) {
            case "Auto" -> vehiculo = new Auto(patente, marca, modelo, horas, precioHora, Integer.parseInt(txtDatoExtra.getText()));
            case "Camioneta" -> vehiculo = new Camioneta(patente, marca, modelo, horas, precioHora, Double.parseDouble(txtDatoExtra.getText()));
            case "Moto" -> vehiculo = new Moto(patente, marca, modelo, horas, precioHora, Integer.parseInt(txtDatoExtra.getText()));
    }
    }

        cerrar();
    }

    @FXML
    private void cancelar() {
        this.vehiculo = null;
        cerrar();
    }

    private void cerrar() {
        Stage stage = (Stage) btnCancelar.getScene().getWindow();
        stage.close();
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }
}
