package org.example.proyectosistemascontables;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.embed.swing.SwingFXUtils;

import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Rectangle;
import javafx.stage.Window;
import org.example.proyectosistemascontables.modelos.DetallesPartidaModel;
import org.example.proyectosistemascontables.modelos.UsuarioModel;
import org.jpedal.PdfDecoderFX;
import org.jpedal.exception.PdfException;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.PDFRenderer;

import javafx.fxml.FXML;
import javafx.scene.layout.Pane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Optional;

public class RegistrarPartidaController {
    @FXML
    private Button btnAdjuntar;

    @FXML
    private Button btnAgregar;

    @FXML
    private Button btnAnterior;

    @FXML
    private Button btnCancelar;

    @FXML
    private Button btnGuardarTodo;

    @FXML
    private Button btnSiguiente;

    @FXML
    private Button btnzoommas;

    @FXML
    private Button btnzoommenos;

    @FXML
    private TableColumn<DetallesPartidaModel,  Button> clBorrar;

    @FXML
    private TableColumn<DetallesPartidaModel, Integer> clCodigo;

    @FXML
    private TableColumn<DetallesPartidaModel, String> clCuenta;

    @FXML
    private TableColumn<DetallesPartidaModel, Double> clDebe;

    @FXML
    private TableColumn<DetallesPartidaModel, Button> clEditar;

    @FXML
    private TableColumn<DetallesPartidaModel, Double> clHaber;

    @FXML
    private ComboBox<String> cmbCuenta;

    @FXML
    private Label lblPagina;

    @FXML
    private Label lblTotalDebe;

    @FXML
    private Label lblTotalHaber;

    @FXML
    private StackPane pnDocumento;

    @FXML
    private TableView<DetallesPartidaModel> tbpartida;

    @FXML
    private TextField txtDebe;

    @FXML
    private TextArea txtDocumento;

    @FXML
    private DatePicker txtFecha;

    @FXML
    private TextField txtHaber;


    private PdfDecoderFX pdfDecoder;

    private PDDocument document;
    private PDFRenderer pdfRenderer;
    private int paginaActual = 1;
    private int totalPaginas = 1;

    // escala inicial
    private double escala = 1.0;
    // Límites y factor de zoom
    private final double ESCALA_MINIMA = 0.2;
    private final double ESCALA_MAXIMA = 3.0;
    private final double FACTOR_ZOOM = 1.25;

    private ImageView imageView = new ImageView();


    public void initialize(){


        this.clCodigo.setCellValueFactory(new PropertyValueFactory<>("id_cuenta"));
        this.clCuenta.setCellValueFactory(new PropertyValueFactory<>("descripcion"));
        this.clDebe.setCellValueFactory(new PropertyValueFactory<>("debe"));
        this.clHaber.setCellValueFactory(new PropertyValueFactory<>("haber"));

        this.clEditar.setCellFactory(e-> new TableCell<>(){
            @Override
            protected void updateItem(Button button, boolean b) {
                super.updateItem(button, b);
                // Cargar la imagen
                Image image = new Image(getClass().getResourceAsStream("/org/example/proyectosistemascontables/img/pen.png"));
                // Crear un ImageView y asignar la imagen al ImageView
                ImageView imageView = new ImageView(image);

                // Establecer el tamaño de la imagen (opcional)
                imageView.setFitWidth(24);  // Ancho
                imageView.setFitHeight(24); // Alto
                imageView.setPreserveRatio(true); // Mantener la relación de aspecto de la imagen

                // Establecer la imagen en el botón
                Button btneditar = new Button("",imageView);
                btneditar.setStyle("-fx-background-color:  #2C3539;");
                btneditar.setContentDisplay(ContentDisplay.CENTER);

                if (b){
                    setGraphic(null);
                }else {
                    btneditar.setOnAction(e->{

//                        anchorform.setVisible(true);
//                        UsuarioModel usuarioModel = getTableView().getItems().get(getIndex());
////                        lblID.setText(String.valueOf(serviciosModel.getServicio_id()));
//                        txtNombre.setText(usuarioModel.getNombre());
//                        txtApellido.setText(usuarioModel.getApellido());
//                        txtEmail.setText(String.valueOf(usuarioModel.getEmail()));
//                        txtUsuario.setText(String.valueOf(usuarioModel.getUsuario()));
//                        txtPassword.setText(String.valueOf(usuarioModel.getPassword()));
//                        txtRol.setText(String.valueOf(usuarioModel.getRol()));
//                        boolean activo = usuarioModel.getActivo();
//                        if (activo){
//                            rbTrue.setSelected(true);
//                            rbFalse.setSelected(false);
//                        }else {
//                            rbFalse.setSelected(true);
//                            rbTrue.setSelected(false);
//                        }
                    });
                    setGraphic(btneditar);
                }
            }
        });

        this.clBorrar.setCellFactory(e-> new TableCell<>(){
            @Override
            protected void updateItem(Button button, boolean b) {
                super.updateItem(button, b);
                // Cargar la imagen
                Image image = new Image(getClass().getResourceAsStream("/org/example/proyectosistemascontables/img/remove.png"));
                // Crear un ImageView y asignar la imagen al ImageView
                ImageView imageView = new ImageView(image);

                // Establecer el tamaño de la imagen (opcional)
                imageView.setFitWidth(24);  // Ancho
                imageView.setFitHeight(24); // Alto
                imageView.setPreserveRatio(true); // Mantener la relación de aspecto de la imagen

                // Establecer la imagen en el botón
                Button btnEliminar = new Button("",imageView);
                btnEliminar.setStyle("-fx-background-color:  #2C3539;");
                btnEliminar.setContentDisplay(ContentDisplay.CENTER);
                if (b){
                    setGraphic(null);
                }else {
                    btnEliminar.setOnAction(e->{

                        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Desea eliminar este servicio?");
                        Optional<ButtonType> respuesta = alert.showAndWait();
//                        if (respuesta.get() == ButtonType.OK){
//                            ServiciosModel serviciosModel = getTableView().getItems().get(getIndex());
//                            serviciosModel.delete(serviciosModel.getServicio_id());
//                            cargarDatos();
//                        }
                    });

                    setGraphic(btnEliminar);
                }
            }
        });

        btnAdjuntar.setOnAction(e->{
            try {
                cargarPdf();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }

//            FileChooser fileChooser = new FileChooser();
//            fileChooser.setTitle("Seleccionar archivo de texto o PDF");
//            fileChooser.getExtensionFilters().addAll(
//                    new FileChooser.ExtensionFilter("Archivos de texto (*.txt)", "*.txt"),
//                    new FileChooser.ExtensionFilter("Archivos PDF (*.pdf)", "*.pdf")
//            );
//
//            Window ventana = btnAdjuntar.getScene().getWindow();
//            File archivo = fileChooser.showOpenDialog(ventana);
//            if (archivo == null) return;
//
//            String nombre = archivo.getName().toLowerCase();
//
//            try {
//                pnDocumento.getChildren().clear();
//                txtDocumento.clear();
//
//                if (nombre.endsWith(".txt")) {
//                    String contenido = Files.readString(archivo.toPath());
//                    txtDocumento.setText(contenido);
//                    txtDocumento.setVisible(true);
//                    pnDocumento.setVisible(false);
//
//                } else if (nombre.endsWith(".pdf")) {
//                    pnDocumento.setVisible(true);
//                    txtDocumento.setVisible(false);
//                    this.pdfDecoder = new PdfDecoderFX();
//                    // Abrir archivo PDF
//                    pdfDecoder.openPdfFile(archivo.getAbsolutePath());
//
//
//                    int totalPaginas = pdfDecoder.getPageCount();
//                    System.out.println("Total de páginas PDF: " + totalPaginas);
//
//                    // Ajustar parámetros: escala 1.0f, página 1, rotación 0
//                    this.totalPaginas = pdfDecoder.getPageCount();
//                    paginaActual = 1;
//
//                    pnDocumento.getChildren().clear();
//                    pnDocumento.getChildren().add(pdfDecoder);
//
//                   // Mostrar la primera página ajustada al tamaño del contenedor
//                    Platform.runLater(() -> mostrarPagina(1));
//                    mostrarPagina(1);
//
//                } else {
//                    txtDocumento.setText("Tipo de archivo no compatible.");
//                }
//
//
//            } catch (IOException | PdfException ex) {
//                txtDocumento.setText("Error al procesar el archivo: " + ex.getMessage());
//                ex.printStackTrace();
//            }

        });
        btnAnterior.setOnAction(e -> mostrarPagina2(paginaActual - 1));
        btnSiguiente.setOnAction(e -> mostrarPagina2(paginaActual + 1));
        // Botón: Zoom +
        btnzoommas.setOnAction(e -> {
            if (escala * FACTOR_ZOOM <= ESCALA_MAXIMA) {
                escala *= FACTOR_ZOOM;
                mostrarPagina2(paginaActual);
            }
        });
       // Botón: Zoom -
        btnzoommenos.setOnAction(e -> {
            if (escala / FACTOR_ZOOM >= ESCALA_MINIMA) {
                escala /= FACTOR_ZOOM;
                mostrarPagina2(paginaActual);
            }
        });
        actualizarBotones();
    }

    private void mostrarPagina(int numero) {
        if (numero >= 1 && numero <= totalPaginas) {
            paginaActual = numero;

            // Obtiene el tamaño del StackPane contenedor
            double contenedorAncho = pnDocumento.getWidth();
            double contenedorAlto = pnDocumento.getHeight();

            // Obtiene el tamaño real de la página PDF (sin escala)
            float pdfAncho = pdfDecoder.getPdfPageData().getCropBoxWidth(numero);
            float pdfAlto = pdfDecoder.getPdfPageData().getCropBoxHeight(numero);

            // Calcula la escala para que encaje en el contenedor (proporcional)
            float escalaAncho = (float) (contenedorAncho / pdfAncho);
            float escalaAlto = (float) (contenedorAlto / pdfAlto);
            float escala = Math.min(escalaAncho, escalaAlto); // escala proporcional

            Platform.runLater(() -> {
//                pdfDecoder.getFormRenderer().removeAllListeners();
                // Establece parámetros de página
                pdfDecoder.setPageParameters(escala, numero, 0); // escala, número de página, rotación
                // 🔧 Evita el error de formularios mal conectados

                pdfDecoder.decodePage(numero);

                actualizarLabelPagina();
            });

        }
    }
    private void actualizarLabelPagina() {
        lblPagina.setText("Página " + paginaActual + " de " + totalPaginas);
        btnAnterior.setDisable(paginaActual == 1);
        btnSiguiente.setDisable(paginaActual == totalPaginas);
    }
    private void cargarPdf() throws IOException {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Seleccionar archivo de texto o PDF");
            fileChooser.getExtensionFilters().addAll(
                    new FileChooser.ExtensionFilter("Archivos de texto (*.txt)", "*.txt"),
                    new FileChooser.ExtensionFilter("Archivos PDF (*.pdf)", "*.pdf")
            );

            Window ventana = btnAdjuntar.getScene().getWindow();
            File archivo = fileChooser.showOpenDialog(ventana);
            if (archivo == null) return;

            String nombre = archivo.getName().toLowerCase();

            try {
                pnDocumento.getChildren().clear();
                txtDocumento.clear();

                if (nombre.endsWith(".txt")) {
                    String contenido = Files.readString(archivo.toPath());
                    txtDocumento.setText(contenido);
                    txtDocumento.setVisible(true);
                    pnDocumento.setVisible(false);

                } else if (nombre.endsWith(".pdf")){
                    pnDocumento.setVisible(true);
                    txtDocumento.setVisible(false);
                    // Cerrar documento anterior si existe
                    try {
                        if (document != null) {
                            document.close();
                        }
                    } catch (IOException ex) {
                        ex.printStackTrace();
                    }

                    try {
                        document = PDDocument.load(archivo);
                        totalPaginas = document.getNumberOfPages();
                        pdfRenderer = new PDFRenderer(document);
                        paginaActual = 0;  // 0 es la primera página (PDFBox usa índice base 0)
                        mostrarPagina2(paginaActual);
//                        mostrarPagina2();
                    } catch (IOException ex) {
                        ex.printStackTrace();
                    }
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }

    }
    private void mostrarPagina2(int numero) {
        if (document == null) return;
        if (numero < 0 || numero >= totalPaginas) return;

        try {
            paginaActual = numero;

            BufferedImage buffered = pdfRenderer.renderImage(paginaActual, (float) escala);
            WritableImage fxImage = SwingFXUtils.toFXImage(buffered, null);

            ImageView imageView = new ImageView(fxImage);
            imageView.setPreserveRatio(true);
            imageView.setFitWidth(fxImage.getWidth());
            imageView.setFitHeight(fxImage.getHeight());

            // Limpiar el StackPane y agregar solo el nuevo ImageView
            pnDocumento.getChildren().clear();
            pnDocumento.getChildren().add(imageView);

            lblPagina.setText("Página " + (paginaActual + 1) + " de " + totalPaginas);
            actualizarBotones();
            btnzoommas.setDisable(escala >= ESCALA_MAXIMA);
            btnzoommenos.setDisable(escala <= ESCALA_MINIMA);

        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
    private void actualizarBotones() {
        btnAnterior.setDisable(paginaActual <= 0);
        btnSiguiente.setDisable(paginaActual >= totalPaginas - 1);
    }

    private void Llenartabla(){
        ObservableList<DetallesPartidaModel> detalle = FXCollections.observableArrayList();

    }

}
