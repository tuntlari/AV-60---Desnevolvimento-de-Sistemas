package gui;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class viewcontrollers {

	@FXML
	private Circle rosa;

	private double x1;

	private double y1;

	@FXML
	public void ESQUERDAROSA(ActionEvent e) {
		rosa.setCenterX(x1 -= 10);
	}

	@FXML
	public void DIREITAROSA(ActionEvent e) {
		rosa.setCenterX(x1 += 10);
	}

	@FXML
	public void BAIXOROSA(ActionEvent e) {
		rosa.setCenterY(y1 += 10);
	}

	@FXML
	public void CIMAROSA(ActionEvent e) {
		rosa.setCenterY(y1 -= 10);
	}

	@FXML
	private Circle azul;

	private double x2;

	private double y2;

	@FXML
	public void ESQUERDAAZUL(ActionEvent e) {
		azul.setCenterX(x2 -= 10);
	}

	@FXML
	public void DIREITAAZUL(ActionEvent e) {
		azul.setCenterX(x2 += 10);
	}

	@FXML
	public void BAIXOAZUL(ActionEvent e) {
		azul.setCenterY(y2 += 10);
	}

	@FXML
	public void CIMAAZUL(ActionEvent e) {
		azul.setCenterY(y2 -= 10);
	}

	@FXML
	private Circle roxo;

	private double x3;

	private double y3;

	@FXML
	public void ESQUERDAROXO(ActionEvent e) {
		roxo.setCenterX(x3 -= 10);
	}

	@FXML
	public void DIREITAROXO(ActionEvent e) {
		roxo.setCenterX(x3 += 10);
	}

	@FXML
	public void BAIXOROXO(ActionEvent e) {
		roxo.setCenterY(y3 += 10);
	}

	@FXML
	public void CIMAROXO(ActionEvent e) {
		roxo.setCenterY(y3 -= 10);
	}

	@FXML
	private Circle amarelo;

	private double x4;

	private double y4;

	@FXML
	public void ESQUERDAAMARELO(ActionEvent e) {
		amarelo.setCenterX(x4 -= 10);
	}

	@FXML
	public void DIREITAAMARELO(ActionEvent e) {
		amarelo.setCenterX(x4 += 10);
	}

	@FXML
	public void BAIXOAMARELO(ActionEvent e) {
		amarelo.setCenterY(y4 += 10);
	}

	@FXML
	public void CIMAAMARELO(ActionEvent e) {
		amarelo.setCenterY(y4 -= 10);
	}

	@FXML
	public void switchScene1(ActionEvent e) throws IOException {
		Parent parent = FXMLLoader.load(getClass().getResource("view1.fxml"));
		Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
		Scene scene = new Scene(parent);
		stage.setScene(scene);
		stage.show();
	}

	@FXML
	public void switchScene2(ActionEvent e) throws IOException {
		Parent parent = FXMLLoader.load(getClass().getResource("view2.fxml"));
		Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
		Scene scene = new Scene(parent);
		stage.setScene(scene);
		stage.show();
	}

	@FXML
	public void switchScene3(ActionEvent e) throws IOException {
		Parent parent = FXMLLoader.load(getClass().getResource("view3.fxml"));
		Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
		Scene scene = new Scene(parent);
		stage.setScene(scene);
		stage.show();
	}

	@FXML
	public void switchScene4(ActionEvent e) throws IOException {
		Parent parent = FXMLLoader.load(getClass().getResource("view4.fxml"));
		Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
		Scene scene = new Scene(parent);
		stage.setScene(scene);
		stage.show();
	}

}
