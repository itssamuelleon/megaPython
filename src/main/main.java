package main;

import compilerTools.ErrorLSSL;
import compilerTools.Functions;
import compilerTools.Grammar;
import compilerTools.Production;
import java.awt.Font;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.Properties;
import java.util.ResourceBundle;
import javax.swing.JFileChooser;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;
import javax.swing.event.CaretEvent;
import javax.swing.event.CaretListener;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.text.BadLocationException;
import compilerTools.Token;
import java.awt.Desktop;
import java.io.BufferedReader;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;
import javax.swing.table.DefaultTableModel;
import jflex.exceptions.SilentExit;

public class main extends javax.swing.JFrame {

    public static main mainFrame;

    private String[] filepaths = new String[100];
    private Boolean[] modificado = new Boolean[100];

    private JPanel[] panes = new JPanel[100];
    private JScrollPane[] scrollPanes1 = new JScrollPane[100];
    private JTextArea[] textAreas1 = new JTextArea[100];
    private TextLineNumber[] tln = new TextLineNumber[100];

    private JPopupMenu popupMenu;
    private JMenuItem copyItem;
    private JMenuItem cutItem;
    private JMenuItem pasteItem;

    private String[] columnNames = {"Identificador", "Tipo de Dato", "Valor"};
    private HashMap<String, Simbolo> tablaSimbolos;
    private ArrayList<Production> idDeclaracion, idAsignacion, idSentencia, idProgramaCompleto;

    public static Properties props = new Properties();
    public static ResourceBundle bundle = ResourceBundle.getBundle("language", new Locale("es", "ES"));

    private int numberOfTabs = 0;

    private ArrayList<Token> listaTokens;
    private ArrayList<ErrorLSSL> gestionErrores;

    private GeneradorASM genASM;
    private EnsambladorX86 ex86;
    private Generador3D gen3d;
    private Production tokens;
    private int tokenActual;
    private int nivelAnidamiento = 0;
    private String varTemp;

    public main() {
        initComponents();

        gen3d = new Generador3D();
        genASM = new GeneradorASM();

        tablaSimbolos = new HashMap<>();
        listaTokens = new ArrayList<>();
        gestionErrores = new ArrayList<>();
        idDeclaracion = new ArrayList<>();
        idAsignacion = new ArrayList<>();
        idSentencia = new ArrayList<>();
        idProgramaCompleto = new ArrayList<>();

        setLocationRelativeTo(null); // Centrar la ventana en la pantalla
        setExtendedState(MAXIMIZED_BOTH); // Maximizar la ventana

        // Cargar properties del archivo
        try (FileInputStream fis = new FileInputStream("config.properties")) {
            props.load(fis);
        } catch (IOException e) {
            System.out.println("No existe el archivo config.properties");
        }

        // Crear popup menu
        popupMenu = new JPopupMenu();

        // Crear menu items
        copyItem = new JMenuItem(bundle.getString("copy") + "   (Ctrl+C)");
        cutItem = new JMenuItem(bundle.getString("cut") + "   (Ctrl+X)");
        pasteItem = new JMenuItem(bundle.getString("paste") + "   (Ctrl+V)");

        // Agregar el action listener a cada menu item
        copyItem.addActionListener(e -> textAreas1[jTabbedPane1.getSelectedIndex()].copy());
        cutItem.addActionListener(e -> textAreas1[jTabbedPane1.getSelectedIndex()].cut());
        pasteItem.addActionListener(e -> textAreas1[jTabbedPane1.getSelectedIndex()].paste());

        // Agregar menu items al popup menu
        popupMenu.add(copyItem);
        popupMenu.add(cutItem);
        popupMenu.add(pasteItem);

        // Cargar el idioma de la configuración
        bundle = ResourceBundle.getBundle("language", new Locale(props.getProperty("Idioma", "ES").toLowerCase()));
        actualizarIdioma();

        // Hilo para mostrar la hora local en tiempo real
        Thread clockThread = new Thread(() -> {
            while (true) {
                try {
                    // Obtener la hora actual
                    String time = bundle.getString("local_time") + ": " + new SimpleDateFormat("HH:mm:ss").format(new Date());
                    // Actualizar el label con la hora local
                    SwingUtilities.invokeLater(() -> jLabel2.setText(time));

                    // Esperar 1 segundo
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                    break;
                }
            }
        });
        clockThread.start();

        addWindowListener(new claseSalir()); // Para la confirmación al salir

        restoreTabsState();
        if (props.get("tabIndex") != null) {
            jTabbedPane1.setSelectedIndex(Integer.parseInt((String) props.get("tabIndex")));
        }

        // newFile(); // Crear pestaña por defecto
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jToolBar1 = new javax.swing.JToolBar();
        jButtonNuevo = new javax.swing.JButton();
        jButtonAbrir = new javax.swing.JButton();
        jButtonGuardar = new javax.swing.JButton();
        jButtonCopiar = new javax.swing.JButton();
        jButtonCortar = new javax.swing.JButton();
        jButtonPegar = new javax.swing.JButton();
        jButtonCompilar = new javax.swing.JButton();
        jButtonEjecutar = new javax.swing.JButton();
        jButtonCerrarPestaña = new javax.swing.JButton();
        jButtonAbrir3D = new javax.swing.JButton();
        jButtonAbrir3D2 = new javax.swing.JButton();
        jButtonAbrir3D1 = new javax.swing.JButton();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jTabbedPane2 = new javax.swing.JTabbedPane();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        resultadosdeCompilacion = new javax.swing.JTextArea();
        jTabbedPane3 = new javax.swing.JTabbedPane();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tabladeTokens = new javax.swing.JTable();
        jTabbedPane4 = new javax.swing.JTabbedPane();
        jPanel5 = new javax.swing.JPanel();
        jScrollPane4 = new javax.swing.JScrollPane();
        tabladeSimbolos = new javax.swing.JTable();
        jPanel6 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenuArchivo = new javax.swing.JMenu();
        jMenuItemNuevo = new javax.swing.JMenuItem();
        jMenuItemAbrir = new javax.swing.JMenuItem();
        jMenuItemGuardar = new javax.swing.JMenuItem();
        jMenuItemCerrarProyecto = new javax.swing.JMenuItem();
        jMenuItemSalir = new javax.swing.JMenuItem();
        jMenuEditar = new javax.swing.JMenu();
        jMenuItemCopiar = new javax.swing.JMenuItem();
        jMenuItemCortar = new javax.swing.JMenuItem();
        jMenuItemPegar = new javax.swing.JMenuItem();
        jMenuCompilar = new javax.swing.JMenu();
        jMenuItemCompilar = new javax.swing.JMenuItem();
        jMenuItemEjecutar = new javax.swing.JMenuItem();
        jMenuHerramientas = new javax.swing.JMenu();
        jMenuItemConfiguracion = new javax.swing.JMenuItem();
        jMenuAcercaDe = new javax.swing.JMenu();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("megaPython");
        setIconImage(new javax.swing.ImageIcon(getClass().getResource("/img/icon.png")).getImage());

        jButtonNuevo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/newfile.png"))); // NOI18N
        jButtonNuevo.setText("Nuevo");
        jButtonNuevo.setToolTipText("Nuevo archivo");
        jButtonNuevo.setFocusable(false);
        jButtonNuevo.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButtonNuevo.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jButtonNuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonNuevoActionPerformed(evt);
            }
        });
        jToolBar1.add(jButtonNuevo);

        jButtonAbrir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/open.png"))); // NOI18N
        jButtonAbrir.setText("Abrir");
        jButtonAbrir.setToolTipText("Abrir");
        jButtonAbrir.setFocusable(false);
        jButtonAbrir.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButtonAbrir.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jButtonAbrir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonAbrirActionPerformed(evt);
            }
        });
        jToolBar1.add(jButtonAbrir);

        jButtonGuardar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/save.png"))); // NOI18N
        jButtonGuardar.setText("Guardar");
        jButtonGuardar.setToolTipText("Guardar");
        jButtonGuardar.setFocusable(false);
        jButtonGuardar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButtonGuardar.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jButtonGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonGuardarActionPerformed(evt);
            }
        });
        jToolBar1.add(jButtonGuardar);

        jButtonCopiar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/copy.png"))); // NOI18N
        jButtonCopiar.setText("Copiar");
        jButtonCopiar.setToolTipText("Copiar");
        jButtonCopiar.setFocusable(false);
        jButtonCopiar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButtonCopiar.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jButtonCopiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonCopiarActionPerformed(evt);
            }
        });
        jToolBar1.add(jButtonCopiar);

        jButtonCortar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/cut.png"))); // NOI18N
        jButtonCortar.setText("Cortar");
        jButtonCortar.setToolTipText("Cortar");
        jButtonCortar.setFocusable(false);
        jButtonCortar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButtonCortar.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jButtonCortar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonCortarActionPerformed(evt);
            }
        });
        jToolBar1.add(jButtonCortar);

        jButtonPegar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/paste.png"))); // NOI18N
        jButtonPegar.setText("Pegar");
        jButtonPegar.setToolTipText("Pegar");
        jButtonPegar.setFocusable(false);
        jButtonPegar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButtonPegar.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jButtonPegar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonPegarActionPerformed(evt);
            }
        });
        jToolBar1.add(jButtonPegar);

        jButtonCompilar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/compile.png"))); // NOI18N
        jButtonCompilar.setText("Compilar");
        jButtonCompilar.setToolTipText("Compilar");
        jButtonCompilar.setFocusable(false);
        jButtonCompilar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButtonCompilar.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jButtonCompilar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonCompilarActionPerformed(evt);
            }
        });
        jToolBar1.add(jButtonCompilar);

        jButtonEjecutar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/compileandrun.png"))); // NOI18N
        jButtonEjecutar.setText("Ejecutar");
        jButtonEjecutar.setToolTipText("Ejecutar");
        jButtonEjecutar.setFocusable(false);
        jButtonEjecutar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButtonEjecutar.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jButtonEjecutar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonEjecutarActionPerformed(evt);
            }
        });
        jToolBar1.add(jButtonEjecutar);

        jButtonCerrarPestaña.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/close.png"))); // NOI18N
        jButtonCerrarPestaña.setText("Cerrar Pestaña");
        jButtonCerrarPestaña.setToolTipText("Cerrar Pestaña");
        jButtonCerrarPestaña.setFocusable(false);
        jButtonCerrarPestaña.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButtonCerrarPestaña.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jButtonCerrarPestaña.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonCerrarPestañaActionPerformed(evt);
            }
        });
        jToolBar1.add(jButtonCerrarPestaña);

        jButtonAbrir3D.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/3D.png"))); // NOI18N
        jButtonAbrir3D.setText("Abrir .3D");
        jButtonAbrir3D.setToolTipText("Abrir .3D");
        jButtonAbrir3D.setFocusable(false);
        jButtonAbrir3D.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButtonAbrir3D.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jButtonAbrir3D.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonAbrir3DActionPerformed(evt);
            }
        });
        jToolBar1.add(jButtonAbrir3D);

        jButtonAbrir3D2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/binary.png"))); // NOI18N
        jButtonAbrir3D2.setText("Abrir .asm");
        jButtonAbrir3D2.setToolTipText("Abrir .asm");
        jButtonAbrir3D2.setFocusable(false);
        jButtonAbrir3D2.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButtonAbrir3D2.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jButtonAbrir3D2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonAbrir3D2ActionPerformed(evt);
            }
        });
        jToolBar1.add(jButtonAbrir3D2);

        jButtonAbrir3D1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/3D.png"))); // NOI18N
        jButtonAbrir3D1.setText("Tabla ASM");
        jButtonAbrir3D1.setToolTipText("Tabla ASM");
        jButtonAbrir3D1.setFocusable(false);
        jButtonAbrir3D1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButtonAbrir3D1.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jButtonAbrir3D1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonAbrir3D1ActionPerformed(evt);
            }
        });
        jToolBar1.add(jButtonAbrir3D1);

        resultadosdeCompilacion.setEditable(false);
        resultadosdeCompilacion.setColumns(20);
        resultadosdeCompilacion.setRows(5);
        resultadosdeCompilacion.setText("***** Generación de clases correcta *****");
        jScrollPane2.setViewportView(resultadosdeCompilacion);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 485, Short.MAX_VALUE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 42, Short.MAX_VALUE)
        );

        jTabbedPane2.addTab("Resultados de Compilación", jPanel4);

        tabladeTokens.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Token", "Lexema", "[Renglón, Columna]"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane3.setViewportView(tabladeTokens);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 153, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 219, Short.MAX_VALUE)
        );

        jTabbedPane3.addTab("Tabla de Tokens", jPanel3);

        tabladeSimbolos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Identificador", "Tipo de Dato", "Valor"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane4.setViewportView(tabladeSimbolos);

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 141, Short.MAX_VALUE)
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 42, Short.MAX_VALUE)
        );

        jTabbedPane4.addTab("Tabla de Símbolos", jPanel5);

        jPanel6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel1.setText("Renglón: 1   |   Columna: 1");

        jLabel2.setText("Hora Local: 15:00");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel2)
                .addContainerGap())
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(jLabel1)
                .addComponent(jLabel2))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jToolBar1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTabbedPane1)
                            .addComponent(jTabbedPane2))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jTabbedPane4)
                                .addGap(12, 12, 12))
                            .addComponent(jTabbedPane3)))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jToolBar1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jTabbedPane1)
                    .addComponent(jTabbedPane3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jTabbedPane2)
                    .addComponent(jTabbedPane4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jMenuBar1.setBorder(null);

        jMenuArchivo.setText("Archivo");

        jMenuItemNuevo.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_N, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        jMenuItemNuevo.setText("Nuevo");
        jMenuItemNuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemNuevoActionPerformed(evt);
            }
        });
        jMenuArchivo.add(jMenuItemNuevo);

        jMenuItemAbrir.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_A, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        jMenuItemAbrir.setText("Abrir");
        jMenuItemAbrir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemAbrirActionPerformed(evt);
            }
        });
        jMenuArchivo.add(jMenuItemAbrir);

        jMenuItemGuardar.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_G, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        jMenuItemGuardar.setText("Guardar");
        jMenuItemGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemGuardarActionPerformed(evt);
            }
        });
        jMenuArchivo.add(jMenuItemGuardar);

        jMenuItemCerrarProyecto.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_F, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        jMenuItemCerrarProyecto.setText("Cerrar Proyecto");
        jMenuArchivo.add(jMenuItemCerrarProyecto);

        jMenuItemSalir.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_O, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        jMenuItemSalir.setText("Salir");
        jMenuItemSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemSalirActionPerformed(evt);
            }
        });
        jMenuArchivo.add(jMenuItemSalir);

        jMenuBar1.add(jMenuArchivo);

        jMenuEditar.setText("Editar");

        jMenuItemCopiar.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_C, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        jMenuItemCopiar.setText("Copiar");
        jMenuItemCopiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemCopiarActionPerformed(evt);
            }
        });
        jMenuEditar.add(jMenuItemCopiar);

        jMenuItemCortar.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_X, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        jMenuItemCortar.setText("Cortar");
        jMenuItemCortar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemCortarActionPerformed(evt);
            }
        });
        jMenuEditar.add(jMenuItemCortar);

        jMenuItemPegar.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_V, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        jMenuItemPegar.setText("Pegar");
        jMenuItemPegar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemPegarActionPerformed(evt);
            }
        });
        jMenuEditar.add(jMenuItemPegar);

        jMenuBar1.add(jMenuEditar);

        jMenuCompilar.setText("Compilar");

        jMenuItemCompilar.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_F3, 0));
        jMenuItemCompilar.setText("Compilar");
        jMenuItemCompilar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemCompilarActionPerformed(evt);
            }
        });
        jMenuCompilar.add(jMenuItemCompilar);

        jMenuItemEjecutar.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_F5, 0));
        jMenuItemEjecutar.setText("Ejecutar");
        jMenuItemEjecutar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemEjecutarActionPerformed(evt);
            }
        });
        jMenuCompilar.add(jMenuItemEjecutar);

        jMenuBar1.add(jMenuCompilar);

        jMenuHerramientas.setText("Herramientas");

        jMenuItemConfiguracion.setText("Configuración");
        jMenuItemConfiguracion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemConfiguracionActionPerformed(evt);
            }
        });
        jMenuHerramientas.add(jMenuItemConfiguracion);

        jMenuBar1.add(jMenuHerramientas);

        jMenuAcercaDe.setText("Acerca de");
        jMenuBar1.add(jMenuAcercaDe);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jMenuItemNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemNuevoActionPerformed
        crearNuevaPestana();
    }//GEN-LAST:event_jMenuItemNuevoActionPerformed

    private void jMenuItemGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemGuardarActionPerformed
        guardarDialogo(jTabbedPane1.getSelectedIndex());
    }//GEN-LAST:event_jMenuItemGuardarActionPerformed

    private void jMenuItemSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemSalirActionPerformed
        confirmacionSalir();
    }//GEN-LAST:event_jMenuItemSalirActionPerformed

    private void jMenuItemCopiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemCopiarActionPerformed
        if (numberOfTabs != 0) {
            textAreas1[jTabbedPane1.getSelectedIndex()].copy();
        }
    }//GEN-LAST:event_jMenuItemCopiarActionPerformed

    private void jMenuItemCortarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemCortarActionPerformed
        if (numberOfTabs != 0) {
            textAreas1[jTabbedPane1.getSelectedIndex()].cut();
        }
    }//GEN-LAST:event_jMenuItemCortarActionPerformed

    private void jMenuItemPegarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemPegarActionPerformed
        if (numberOfTabs != 0) {
            textAreas1[jTabbedPane1.getSelectedIndex()].paste();
        }
    }//GEN-LAST:event_jMenuItemPegarActionPerformed

    private void jButtonNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonNuevoActionPerformed
        crearNuevaPestana();
    }//GEN-LAST:event_jButtonNuevoActionPerformed

    private void jButtonGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonGuardarActionPerformed
        guardarDialogo(jTabbedPane1.getSelectedIndex());
    }//GEN-LAST:event_jButtonGuardarActionPerformed

    private void jButtonCopiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonCopiarActionPerformed
        if (numberOfTabs != 0) {
            textAreas1[jTabbedPane1.getSelectedIndex()].copy();
        }
    }//GEN-LAST:event_jButtonCopiarActionPerformed

    private void jButtonCortarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonCortarActionPerformed
        if (numberOfTabs != 0) {
            textAreas1[jTabbedPane1.getSelectedIndex()].cut();
        }
    }//GEN-LAST:event_jButtonCortarActionPerformed

    private void jButtonPegarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonPegarActionPerformed
        if (numberOfTabs != 0) {
            textAreas1[jTabbedPane1.getSelectedIndex()].paste();
        }
    }//GEN-LAST:event_jButtonPegarActionPerformed

    private void jMenuItemAbrirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemAbrirActionPerformed
        abrirArchivo();
    }//GEN-LAST:event_jMenuItemAbrirActionPerformed

    private void jButtonAbrirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonAbrirActionPerformed
        abrirArchivo();
    }//GEN-LAST:event_jButtonAbrirActionPerformed

    private void jButtonCompilarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonCompilarActionPerformed
        compilar();
    }//GEN-LAST:event_jButtonCompilarActionPerformed

    private void jMenuItemCompilarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemCompilarActionPerformed
        compilar();
    }//GEN-LAST:event_jMenuItemCompilarActionPerformed

    private void jButtonEjecutarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonEjecutarActionPerformed
        guardarDialogo(jTabbedPane1.getSelectedIndex());
        Ejecutar();
    }//GEN-LAST:event_jButtonEjecutarActionPerformed

    private void jMenuItemEjecutarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemEjecutarActionPerformed
        Ejecutar();
    }//GEN-LAST:event_jMenuItemEjecutarActionPerformed

    private void jButtonCerrarPestañaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonCerrarPestañaActionPerformed
        if (numberOfTabs == 0) {
            return;
        }

        int haSidoGuardado = 1;
        if (modificado[jTabbedPane1.getSelectedIndex()]) {
            int opcion = JOptionPane.showConfirmDialog(this,
                    "¿Deseas guardar los cambios?", "Guardar archivo",
                    JOptionPane.YES_NO_OPTION);

            if (opcion == JOptionPane.YES_OPTION) {
                haSidoGuardado = guardarDialogo(jTabbedPane1.getSelectedIndex());
            }
        }
        if (haSidoGuardado == 1) {
            // Recorrerlos 1 hacia atrás
            for (int i = jTabbedPane1.getSelectedIndex(); i < 99; i++) {
                filepaths[i] = filepaths[i + 1];
                modificado[i] = modificado[i + 1];

                panes[i] = panes[i + 1];
                scrollPanes1[i] = scrollPanes1[i + 1];
                textAreas1[i] = textAreas1[i + 1];
                tln[i] = tln[i + 1];
            }

            filepaths[99] = null;
            modificado[99] = false;

            panes[99] = null;
            scrollPanes1[99] = null;
            textAreas1[99] = null;
            tln[99] = null;

            jTabbedPane1.removeTabAt(jTabbedPane1.getSelectedIndex());

            numberOfTabs--;
        }
    }//GEN-LAST:event_jButtonCerrarPestañaActionPerformed

    private void jMenuItemConfiguracionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemConfiguracionActionPerformed
        new Configuracion().setVisible(true);
    }//GEN-LAST:event_jMenuItemConfiguracionActionPerformed

    private void jButtonAbrir3DActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonAbrir3DActionPerformed
        try {
            String filePath = filepaths[jTabbedPane1.getSelectedIndex()].replace(".mp", ".3D");

            File file = new File(filePath);

            // Check if Desktop API is supported on the current platform
            if (Desktop.isDesktopSupported()) {
                Desktop desktop = Desktop.getDesktop();

                // Check if the open operation is supported
                if (desktop.isSupported(Desktop.Action.OPEN)) {
                    desktop.open(file);
                    System.out.println("Opened " + filePath + " with the default application.");
                } else {
                    System.out.println("Open operation is not supported on this platform.");
                }
            } else {
                System.out.println("Desktop API is not supported on this platform.");
            }

        } catch (IOException e) {
            System.err.println("Error opening file: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println("Invalid file path: " + e.getMessage());
        }
    }//GEN-LAST:event_jButtonAbrir3DActionPerformed

    private void jButtonAbrir3D1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonAbrir3D1ActionPerformed
        mostrarTablaSimbolos(ex86);
    }//GEN-LAST:event_jButtonAbrir3D1ActionPerformed

    private void jButtonAbrir3D2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonAbrir3D2ActionPerformed
        try {
            String filePath = filepaths[jTabbedPane1.getSelectedIndex()].replace(".mp", ".asm");

            File file = new File(filePath);

            // Check if Desktop API is supported on the current platform
            if (Desktop.isDesktopSupported()) {
                Desktop desktop = Desktop.getDesktop();

                // Check if the open operation is supported
                if (desktop.isSupported(Desktop.Action.OPEN)) {
                    desktop.open(file);
                    System.out.println("Opened " + filePath + " with the default application.");
                } else {
                    System.out.println("Open operation is not supported on this platform.");
                }
            } else {
                System.out.println("Desktop API is not supported on this platform.");
            }

        } catch (IOException e) {
            System.err.println("Error opening file: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println("Invalid file path: " + e.getMessage());
        }
    }//GEN-LAST:event_jButtonAbrir3D2ActionPerformed

    public void actualizarIdioma() {
        // Actualizar el idioma
        copyItem.setText(bundle.getString("copy") + "   (Ctrl+C)");
        cutItem.setText(bundle.getString("cut") + "   (Ctrl+X)");
        pasteItem.setText(bundle.getString("paste") + "   (Ctrl+V)");

        jMenuArchivo.setText(bundle.getString("file"));
        jMenuItemNuevo.setText(bundle.getString("new"));
        jMenuItemAbrir.setText(bundle.getString("open"));
        jMenuItemGuardar.setText(bundle.getString("save"));
        jMenuItemCerrarProyecto.setText(bundle.getString("close_project"));
        jMenuItemSalir.setText(bundle.getString("exit"));

        jMenuEditar.setText(bundle.getString("edit"));
        jMenuItemCopiar.setText(bundle.getString("copy"));
        jMenuItemCortar.setText(bundle.getString("cut"));
        jMenuItemPegar.setText(bundle.getString("paste"));

        jMenuCompilar.setText(bundle.getString("compile"));
        jMenuItemCompilar.setText(bundle.getString("compile"));
        jMenuItemEjecutar.setText(bundle.getString("run"));

        jMenuHerramientas.setText(bundle.getString("tools"));
        jMenuItemConfiguracion.setText(bundle.getString("settings"));

        jMenuAcercaDe.setText(bundle.getString("about"));

        jButtonNuevo.setText(bundle.getString("new"));
        jButtonAbrir.setText(bundle.getString("open"));
        jButtonGuardar.setText(bundle.getString("save"));
        jButtonCopiar.setText(bundle.getString("copy"));
        jButtonCortar.setText(bundle.getString("cut"));
        jButtonPegar.setText(bundle.getString("paste"));
        jButtonCompilar.setText(bundle.getString("compile"));
        jButtonEjecutar.setText(bundle.getString("run"));
        jButtonCerrarPestaña.setText(bundle.getString("close_tab"));
        jButtonAbrir3D.setText(bundle.getString("open_3d"));

        jButtonNuevo.setToolTipText(bundle.getString("new"));
        jButtonAbrir.setToolTipText(bundle.getString("open"));
        jButtonGuardar.setToolTipText(bundle.getString("save"));
        jButtonCopiar.setToolTipText(bundle.getString("copy"));
        jButtonCortar.setToolTipText(bundle.getString("cut"));
        jButtonPegar.setToolTipText(bundle.getString("paste"));
        jButtonCompilar.setToolTipText(bundle.getString("compile"));
        jButtonEjecutar.setToolTipText(bundle.getString("run"));
        jButtonCerrarPestaña.setToolTipText(bundle.getString("close_tab"));
        jButtonAbrir3D.setToolTipText(bundle.getString("open_3d"));

        jTabbedPane2.setTitleAt(0, bundle.getString("compilation_results"));
        jTabbedPane3.setTitleAt(0, bundle.getString("token_table"));
        jTabbedPane4.setTitleAt(0, bundle.getString("symbol_table"));

        jLabel1.repaint();

        tabladeTokens.getColumnModel().getColumn(0).setHeaderValue(bundle.getString("token_table_0"));
        tabladeTokens.getColumnModel().getColumn(1).setHeaderValue(bundle.getString("token_table_1"));
        tabladeTokens.getColumnModel().getColumn(2).setHeaderValue(bundle.getString("token_table_2"));
        tabladeTokens.getTableHeader().revalidate();
        tabladeTokens.getTableHeader().repaint();

        tabladeSimbolos.getColumnModel().getColumn(0).setHeaderValue(bundle.getString("symbol_table_0"));
        tabladeSimbolos.getColumnModel().getColumn(1).setHeaderValue(bundle.getString("symbol_table_1"));
        tabladeSimbolos.getColumnModel().getColumn(2).setHeaderValue(bundle.getString("symbol_table_2"));
        tabladeTokens.getTableHeader().revalidate();
        tabladeTokens.getTableHeader().repaint();

        // Renglón, columna y hora local se actualizan en el Timer
    }

    public int compilar() {
        if (numberOfTabs == 0) { // Si no hay pestañas, no hacer nada
            return 0;
        }
        if (filepaths[jTabbedPane1.getSelectedIndex()] == null) { // Si no está guardado el archivo, mostrar una alerta
            JOptionPane.showMessageDialog(null, "¡Primero debes guardar el archivo! ", "Warning", JOptionPane.WARNING_MESSAGE);
            return -1;
        }

        resultadosdeCompilacion.setText("Ruta: " + filepaths[jTabbedPane1.getSelectedIndex()] + "\n");

        // Limpiar todo
        tablaSimbolos.clear();
        listaTokens.clear();
        gestionErrores.clear();
        idDeclaracion.clear();
        idAsignacion.clear();
        idSentencia.clear();
        idProgramaCompleto.clear();
        Functions.clearDataInTable(tabladeTokens);
        Functions.clearDataInTable(tabladeSimbolos);
        gen3d.reiniciarContadores();
        genASM.reiniciarContadores();

        generarAnalizadorLexico(); // Crea la estructura para poder analizar el código
        AnalisisLexico(); // Analiza las palabras reservadas del código
        AnalisisSintactico(); // Analiza la estructura y orden del código y busca errores
        if (gestionErrores.size() > 0) {
            imprimirErrores();
            resultadosdeCompilacion.append("***** Fin de la compilación *****\n");
            return -1;
        }
        AnalisisSemantico();
        if (gestionErrores.size() > 0) {
            imprimirErrores();
            resultadosdeCompilacion.append("***** Fin de la compilación *****\n");
            return -2;
        }
        ConversionCodigoIntermedio();
        //ConversionCodigoEnsamblador();
        ex86 = new EnsambladorX86();
        try {
            ex86.generarCodigo(filepaths[jTabbedPane1.getSelectedIndex()]);
        } catch (IOException ex) {
            System.err.println("Error en la generación de código ensamblador");
        }
        resultadosdeCompilacion.append("\nEl archivo se ha compilado con éxito");
        resultadosdeCompilacion.append("\n***** Fin de la compilación *****");
        return 0;
    }

    private void imprimirErrores() {
        for (ErrorLSSL error : gestionErrores) {
            resultadosdeCompilacion.append(String.valueOf(error) + "\n");
        }
    }

    private void generarAnalizadorLexico() {
        String archivoLexicoJava = System.getProperty("user.dir") + "/src/megaPython/Scanner.java";
        File LexicoJava = new File(archivoLexicoJava);
        if (LexicoJava.exists()) { // Si ya existe el analizador léxico, eliminarlo (se genera uno nuevo al compilarlo)
            LexicoJava.delete();
        }
        String archivoLexicoFlex = System.getProperty("user.dir") + "/src/main/Lexico.flex";

        try {
            jflex.Main.generate(new String[]{archivoLexicoFlex});
        } catch (SilentExit ex) {
            resultadosdeCompilacion.append("***** Error de generación del analizador léxico *****\n");
//            System.exit(1);
        }
    }

    private void AnalisisLexico() {
        System.out.println("\n========== ANÁLISIS LÉXICO ==========");
        try {
            BufferedReader br = new BufferedReader(new FileReader(filepaths[jTabbedPane1.getSelectedIndex()]));
            Scanner lexer = new Scanner(br);
            Token token = lexer.yylex();
            while (token != null) {
                // System.out.println("Token: " + token.getLexicalComp() + ", Lexema: " + token.getLexeme() + ", Línea: " + token.getLine() + ", Columna: " + token.getColumn());
                Object[] arrayToken = {token.getLexicalComp(), token.getLexeme(), "[" + token.getLine() + "," + token.getColumn() + "]"};
                Functions.addRowDataInTable(tabladeTokens, arrayToken);

                listaTokens.add(token);
                token = lexer.yylex();
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void AnalisisSintactico() {
        String si = "tokenIf tokenParentesisInicio (tokenParentesisInicio)* (tokenNot)? (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante) (tokenMenorQue | tokenMenorIgualQue | tokenIgualQue | tokenDiferenteDe | tokenMayorIgualQue | tokenMayorQue) (tokenNot)? (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante) (tokenParentesisFin)* ((tokenAnd | tokenOr) (tokenNot)? (tokenParentesisInicio)* (tokenNot)? (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante) (tokenMenorQue | tokenMenorIgualQue | tokenIgualQue | tokenDiferenteDe | tokenMayorIgualQue | tokenMayorQue) (tokenNot)? (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante) (tokenParentesisFin)*)* tokenParentesisFin tokenLlaveInicio (Sentencias)* tokenLlaveFin";
        String si_no = "tokenElseIf tokenParentesisInicio (tokenParentesisInicio)* (tokenNot)? (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante) (tokenMenorQue | tokenMenorIgualQue | tokenIgualQue | tokenDiferenteDe | tokenMayorIgualQue | tokenMayorQue) (tokenNot)? (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante) (tokenParentesisFin)* ((tokenAnd | tokenOr) (tokenNot)? (tokenParentesisInicio)* (tokenNot)? (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante) (tokenMenorQue | tokenMenorIgualQue | tokenIgualQue | tokenDiferenteDe | tokenMayorIgualQue | tokenMayorQue) (tokenNot)? (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante) (tokenParentesisFin)*)* tokenParentesisFin tokenLlaveInicio (Sentencias | PSi)* tokenLlaveFin";
        String finale = "tokenElse tokenLlaveInicio (Sentencias)* tokenLlaveFin";

        System.out.println("\n========== ANÁLISIS SINTÁCTICO ==========");
        // Eliminar nulos
        listaTokens.removeIf(token -> token == null);

        // Creamos el objeto de tipo Grammar, pasando como parámetro el ArrayList de Tokens y el ArrayList de errores
        Grammar gramatica = new Grammar(listaTokens, gestionErrores);

        // Eliminar errores encontrados por el analizador léxico en el programa fuente para que no interfieran con las agrupaciones
        gramatica.delete(new String[]{"Error", "Error_1", "Error_2", "Error_3"}, 1); // Error 1

        gramatica.loopForFunExecUntilChangeNotDetected(() -> {
            gramatica.group("tokenNumeroEntero", "(tokenParentesisInicio)* (tokenNumeroEntero | tokenPuntoFlotante | tokenIdentificador) (tokenParentesisFin)* ((tokenMas | tokenMenos | tokenMultiplicacion | tokenDivision | tokenModulo) (tokenParentesisInicio)* (tokenNumeroEntero | tokenPuntoFlotante | tokenIdentificador) (tokenParentesisFin)*)+", true);

            gramatica.group("PEscribirLinea", "tokenEscribirLinea tokenParentesisInicio (tokenIdentificador | tokenCadena) (tokenMas (tokenIdentificador | tokenCadena))* tokenParentesisFin tokenPuntocoma", true, idSentencia);
            gramatica.group("PEscribir", "tokenEscribir tokenParentesisInicio (tokenIdentificador | tokenCadena) (tokenMas (tokenIdentificador | tokenCadena))* tokenParentesisFin tokenPuntocoma", true, idSentencia);

            gramatica.group("PLeer", "tokenLeer tokenParentesisInicio tokenIdentificador tokenParentesisFin tokenPuntocoma", true, idSentencia);

            gramatica.group("PAsigSuma", "tokenIdentificador tokenAsignacionSuma (tokenNumeroEntero | tokenPuntoFlotante) tokenPuntocoma", true);
            gramatica.group("PAsigResta", "tokenIdentificador tokenAsignacionResta (tokenNumeroEntero | tokenPuntoFlotante) tokenPuntocoma", true);
            gramatica.group("PAsigMulti", "tokenIdentificador tokenAsignacionMultiplicacion (tokenNumeroEntero | tokenPuntoFlotante) tokenPuntocoma", true);
            gramatica.group("PAsigDiv", "tokenIdentificador tokenAsignacionDivision (tokenNumeroEntero | tokenPuntoFlotante) tokenPuntocoma", true);

            gramatica.group("PIncremento", "tokenIdentificador tokenIncremento tokenPuntocoma", true);
            gramatica.group("PDecremento", "tokenIdentificador tokenDecremento tokenPuntocoma", true);

            gramatica.group("PRetornar", "tokenRetornar (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso)? tokenPuntocoma", true, idSentencia);

            gramatica.group("PDeclaracion", "(tokenNum | tokenTexto | tokenLogico | tokenFlot) tokenIdentificador (tokenAsignacion (tokenPuntoFlotante | tokenVerdadero | tokenFalso | tokenCadena | (tokenParentesisInicio)* (tokenNumeroEntero | tokenIdentificador | tokenPuntoFlotante | tokenVerdadero | tokenFalso | tokenCadena) (tokenParentesisFin)* ((tokenMas | tokenMenos | tokenMultiplicacion | tokenDivision | tokenModulo) (tokenParentesisInicio)* (tokenNumeroEntero | tokenIdentificador | tokenPuntoFlotante | tokenVerdadero | tokenFalso | tokenCadena) (tokenParentesisFin)*)*))? (tokenComa tokenIdentificador (tokenAsignacion (tokenPuntoFlotante | tokenVerdadero | tokenFalso | tokenCadena | (tokenParentesisInicio)* (tokenNumeroEntero | tokenIdentificador | tokenPuntoFlotante | tokenVerdadero | tokenFalso | tokenCadena) (tokenParentesisFin)* ((tokenMas | tokenMenos | tokenMultiplicacion | tokenDivision | tokenModulo) (tokenParentesisInicio)* (tokenNumeroEntero | tokenIdentificador | tokenPuntoFlotante | tokenVerdadero | tokenFalso | tokenCadena) (tokenParentesisFin)*)*))?)* tokenPuntocoma", true, idDeclaracion);
            gramatica.group("PDeclaracion", "(tokenNum | tokenTexto | tokenLogico | tokenFlot) tokenIdentificador tokenAsignacion (tokenParentesisInicio)* (tokenNot)? (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante) (tokenMenorQue | tokenMenorIgualQue | tokenIgualQue | tokenDiferenteDe | tokenMayorIgualQue | tokenMayorQue) (tokenNot)? (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante) (tokenParentesisFin)* ((tokenAnd | tokenOr) (tokenNot)? (tokenParentesisInicio)* (tokenNot)? (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante) (tokenMenorQue | tokenMenorIgualQue | tokenIgualQue | tokenDiferenteDe | tokenMayorIgualQue | tokenMayorQue) (tokenNot)? (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante) (tokenParentesisFin)*)* tokenPuntocoma", true, idDeclaracion);

            // (tokenParentesisInicio)* (tokenNot)? (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante) (tokenMenorQue | tokenMenorIgualQue | tokenIgualQue | tokenDiferenteDe | tokenMayorIgualQue | tokenMayorQue) (tokenNot)? (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante) (tokenParentesisFin)* ((tokenAnd | tokenOr) (tokenNot)? (tokenParentesisInicio)* (tokenNot)? (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante) (tokenMenorQue | tokenMenorIgualQue | tokenIgualQue | tokenDiferenteDe | tokenMayorIgualQue | tokenMayorQue) (tokenNot)? (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante) (tokenParentesisFin)*)*
            gramatica.group("PAsignacion", "tokenIdentificador tokenAsignacion (tokenPuntoFlotante | tokenVerdadero | tokenFalso | tokenCadena | (tokenParentesisInicio)* (tokenNumeroEntero | tokenIdentificador | tokenPuntoFlotante | tokenVerdadero | tokenFalso | tokenCadena) (tokenParentesisFin)* ((tokenMas | tokenMenos | tokenMultiplicacion | tokenDivision | tokenModulo) (tokenParentesisInicio)* (tokenNumeroEntero | tokenIdentificador | tokenPuntoFlotante | tokenVerdadero | tokenFalso | tokenCadena) (tokenParentesisFin)*)*) tokenPuntocoma", true, idAsignacion);
            gramatica.group("PAsignacion", "tokenIdentificador tokenAsignacion (tokenParentesisInicio)* (tokenNot)? (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante) (tokenMenorQue | tokenMenorIgualQue | tokenIgualQue | tokenDiferenteDe | tokenMayorIgualQue | tokenMayorQue) (tokenNot)? (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante) (tokenParentesisFin)* ((tokenAnd | tokenOr) (tokenNot)? (tokenParentesisInicio)* (tokenNot)? (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante) (tokenMenorQue | tokenMenorIgualQue | tokenIgualQue | tokenDiferenteDe | tokenMayorIgualQue | tokenMayorQue) (tokenNot)? (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante) (tokenParentesisFin)*)* tokenPuntocoma", true, idAsignacion);

            gramatica.group("PAsignacion", "tokenIdentificador tokenAsignacion PLlamadaFuncion", true);

            gramatica.group("PLlamadaFuncion", "tokenIdentificador tokenParentesisInicio (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso) (tokenComa (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso))* tokenParentesisFin tokenPuntocoma", true, idSentencia);
        });

        gramatica.group("PSalir", "tokenSalir tokenPuntocoma", true);

        gramatica.group("PParaInside", "PDeclaracion (tokenParentesisInicio)* (tokenNot)? (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante) (tokenMenorQue | tokenMenorIgualQue | tokenIgualQue | tokenDiferenteDe | tokenMayorIgualQue | tokenMayorQue) (tokenNot)? (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante) (tokenParentesisFin)* ((tokenAnd | tokenOr) (tokenNot)? (tokenParentesisInicio)* (tokenNot)? (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante) (tokenMenorQue | tokenMenorIgualQue | tokenIgualQue | tokenDiferenteDe | tokenMayorIgualQue | tokenMayorQue) (tokenNot)? (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante) (tokenParentesisFin)*)* tokenPuntocoma tokenIdentificador (tokenIncremento | tokenDecremento)", true);

        gramatica.loopForFunExecUntilChangeNotDetected(() -> {
            gramatica.group("Sentencias", "PEscribir | PEscribirLinea | PLeer | PFlot | PLogico | PDeclaracion | PTexto | PRetornar | PAsignacion | PAsigSuma | PAsigResta | PAsigMulti | PAsigDiv | PIncremento | PDecremento | PSi | PElegir | PMientras | PPara | DeclaracionFuncion | PLlamadaFuncion", true);

            // (tokenParentesisInicio)* (tokenNot)? (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante) (tokenMenorQue | tokenMenorIgualQue | tokenIgualQue | tokenDiferenteDe | tokenMayorIgualQue | tokenMayorQue) (tokenNot)? (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante) (tokenParentesisFin)* ((tokenAnd | tokenOr) (tokenNot)? (tokenParentesisInicio)* (tokenNot)? (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante) (tokenMenorQue | tokenMenorIgualQue | tokenIgualQue | tokenDiferenteDe | tokenMayorIgualQue | tokenMayorQue) (tokenNot)? (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante) (tokenParentesisFin)*)*
            gramatica.group("else", "tokenElse tokenLlaveInicio (Sentencias)* tokenLlaveFin");
            gramatica.group("elseIf", "tokenElseIf tokenParentesisInicio (tokenParentesisInicio)* (tokenNot)? (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante) (tokenMenorQue | tokenMenorIgualQue | tokenIgualQue | tokenDiferenteDe | tokenMayorIgualQue | tokenMayorQue) (tokenNot)? (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante) (tokenParentesisFin)* ((tokenAnd | tokenOr) (tokenNot)? (tokenParentesisInicio)* (tokenNot)? (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante) (tokenMenorQue | tokenMenorIgualQue | tokenIgualQue | tokenDiferenteDe | tokenMayorIgualQue | tokenMayorQue) (tokenNot)? (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante) (tokenParentesisFin)*)* tokenParentesisFin tokenLlaveInicio (Sentencias | PSi)* tokenLlaveFin", true);
            gramatica.group("si", "tokenIf tokenParentesisInicio (tokenParentesisInicio)* (tokenNot)? (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante) (tokenMenorQue | tokenMenorIgualQue | tokenIgualQue | tokenDiferenteDe | tokenMayorIgualQue | tokenMayorQue) (tokenNot)? (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante) (tokenParentesisFin)* ((tokenAnd | tokenOr) (tokenNot)? (tokenParentesisInicio)* (tokenNot)? (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante) (tokenMenorQue | tokenMenorIgualQue | tokenIgualQue | tokenDiferenteDe | tokenMayorIgualQue | tokenMayorQue) (tokenNot)? (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante) (tokenParentesisFin)*)* tokenParentesisFin tokenLlaveInicio (Sentencias)* tokenLlaveFin", true);

            //gramatica.group("elseIfChain", "elseIf*", true);
            gramatica.group("si", "si elseIf* else?", true);
            gramatica.group("si", "si elseIf*", true);
            gramatica.group("si", "si else?", true);
            gramatica.group("PSi", "si", true, idSentencia);

            //gramatica.group("PSi", si+" ("+si_no+")* ("+finale+")?", true, idSentencia);
            gramatica.group("PDefecto", "tokenDefecto tokenDosPuntos (Sentencias)* PSalir", true);
            gramatica.group("PCaso", "tokenCaso (tokenNumeroEntero | tokenPuntoFlotante | tokenCadena | tokenVerdadero | tokenFalso) tokenDosPuntos (Sentencias)* PSalir", true);
            gramatica.group("PElegir", "tokenElegir tokenParentesisInicio tokenIdentificador tokenParentesisFin tokenLlaveInicio (PCaso)+ (PDefecto)? tokenLlaveFin", true, idSentencia);

            gramatica.group("PMientras", "tokenMientras tokenParentesisInicio (tokenParentesisInicio)* (tokenNot)? (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante) (tokenMenorQue | tokenMenorIgualQue | tokenIgualQue | tokenDiferenteDe | tokenMayorIgualQue | tokenMayorQue) (tokenNot)? (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante) (tokenParentesisFin)* ((tokenAnd | tokenOr) (tokenNot)? (tokenParentesisInicio)* (tokenNot)? (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante) (tokenMenorQue | tokenMenorIgualQue | tokenIgualQue | tokenDiferenteDe | tokenMayorIgualQue | tokenMayorQue) (tokenNot)? (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante) (tokenParentesisFin)*)* tokenParentesisFin tokenLlaveInicio (Sentencias)* tokenLlaveFin", true, idSentencia);

            gramatica.group("PPara", "tokenPara tokenParentesisInicio PParaInside tokenParentesisFin tokenLlaveInicio (Sentencias)* tokenLlaveFin", true, idSentencia);

            gramatica.group("DeclaracionFuncion", "(tokenNulo | tokenNum | tokenFlot | tokenTexto | tokenLogico) tokenIdentificador tokenParentesisInicio ((tokenNulo | tokenNum | tokenFlot | tokenTexto | tokenLogico) tokenIdentificador)? (tokenComa (tokenNulo | tokenNum | tokenFlot | tokenTexto | tokenLogico) tokenIdentificador)* tokenParentesisFin tokenLlaveInicio (Sentencias)* tokenLlaveFin", true, idProgramaCompleto);
        });

        gramatica.loopForFunExecUntilChangeNotDetected(() -> {
            // Errores
            gramatica.group("PEscribirLinea", "tokenEscribirLinea tokenParentesisInicio (tokenIdentificador | tokenCadena) (tokenMas (tokenIdentificador | tokenCadena))* tokenParentesisFin", true, 2, "[Línea #] Error 2: Falta el punto y coma");
            gramatica.group("PEscribirLinea", "tokenEscribirLinea (tokenIdentificador | tokenCadena) (tokenMas (tokenIdentificador | tokenCadena))* tokenParentesisFin tokenPuntocoma", true, 3, "[Línea #] Error 3: Falta el paréntesis de inicio");
            gramatica.group("PEscribirLinea", "tokenEscribirLinea tokenParentesisInicio (tokenIdentificador | tokenCadena) (tokenMas (tokenIdentificador | tokenCadena))* tokenPuntocoma", true, 4, "[Línea #] Error 4: Falta el paréntesis final");

            gramatica.group("PEscribir", "tokenEscribir tokenParentesisInicio (tokenIdentificador | tokenCadena) (tokenMas (tokenIdentificador | tokenCadena))* tokenParentesisFin", true, 5, "[Línea #] Error 5: Falta el punto y coma");
            gramatica.group("PEscribir", "tokenEscribir (tokenIdentificador | tokenCadena) (tokenMas (tokenIdentificador | tokenCadena))* tokenParentesisFin tokenPuntocoma", true, 6, "[Línea #] Error 6: Falta el paréntesis de inicio");
            gramatica.group("PEscribir", "tokenEscribir tokenParentesisInicio (tokenIdentificador | tokenCadena) (tokenMas (tokenIdentificador | tokenCadena))* tokenPuntocoma", true, 7, "[Línea #] Error 7: Falta el paréntesis final");

            gramatica.group("PLeer", "tokenLeer tokenParentesisInicio tokenIdentificador tokenParentesisFin", true, 8, "[Línea #] Error 8: Falta el punto y coma");
            gramatica.group("PLeer", "tokenLeer tokenIdentificador tokenParentesisFin tokenPuntocoma", true, 9, "[Línea #] Error 9: Falta el paréntesis de inicio");
            gramatica.group("PLeer", "tokenLeer tokenParentesisInicio tokenIdentificador tokenPuntocoma", true, 10, "[Línea #] Error 10: Falta el paréntesis final");

            gramatica.group("PAsigSuma", "tokenIdentificador tokenAsignacionSuma (tokenNumeroEntero | tokenPuntoFlotante)", true, 27, "[Línea #] Error 27: Falta el punto y coma");
            gramatica.group("PAsigSuma", "tokenIdentificador tokenAsignacionSuma tokenPuntocoma", true, 28, "[Línea #] Error 28: Falta el valor a sumar");

            gramatica.group("PAsigResta", "tokenIdentificador tokenAsignacionResta (tokenNumeroEntero | tokenPuntoFlotante)", true, 29, "[Línea #] Error 29: Falta el punto y coma");
            gramatica.group("PAsigResta", "tokenIdentificador tokenAsignacionResta tokenPuntocoma", true, 30, "[Línea #] Error 30: Falta el valor a restar");

            gramatica.group("PAsigMulti", "tokenIdentificador tokenAsignacionMultiplicacion (tokenNumeroEntero | tokenPuntoFlotante)", true, 31, "[Línea #] Error 31: Falta el punto y coma");
            gramatica.group("PAsigMulti", "tokenIdentificador tokenAsignacionMultiplicacion tokenPuntocoma", true, 32, "[Línea #] Error 32: Falta el valor a multiplicar");

            gramatica.group("PAsigDiv", "tokenIdentificador tokenAsignacionDivision (tokenNumeroEntero | tokenPuntoFlotante)", true, 33, "[Línea #] Error 33: Falta el punto y coma");
            gramatica.group("PAsigDiv", "tokenIdentificador tokenAsignacionDivision tokenPuntocoma", true, 34, "[Línea #] Error 34: Falta el valor a dividir");

            gramatica.group("PIncremento", "tokenIdentificador tokenIncremento", true, 35, "[Línea #] Error 35: Falta el punto y coma");
            gramatica.group("PIncremento", "tokenIdentificador tokenIncremento (tokenNumeroEntero | tokenPuntoFlotante) tokenPuntocoma", true, 36, "[Línea #] Error 36: Se esperaba un punto y coma");

            gramatica.group("PDecremento", "tokenIdentificador tokenDecremento", true, 37, "[Línea #] Error 37: Falta el punto y coma");
            gramatica.group("PDecremento", "tokenIdentificador tokenDecremento (tokenNumeroEntero | tokenPuntoFlotante) tokenPuntocoma", true, 38, "[Línea #] Error 38: Se esperaba un punto y coma");

            gramatica.group("PRetornar", "tokenRetornar (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso)?", true, 39, "[Línea #] Error 39: Falta el punto y coma");

            gramatica.group("PFlot", "tokenFlot tokenIdentificador (tokenComa tokenIdentificador)*", true, 11, "[Línea #] Error 11: Falta el punto y coma");
            gramatica.group("PFlot", "tokenFlot tokenIdentificador (tokenIdentificador)* tokenPuntocoma", true, 12, "[Línea #] Error 12: Falta una o más comas");

            gramatica.group("PFlot", "tokenFlot tokenIdentificador tokenAsignacion tokenPuntoFlotante", true, 13, "[Línea #] Error 13: Falta el punto y coma");
            gramatica.group("PFlot", "tokenFlot tokenIdentificador tokenAsignacion tokenPuntocoma", true, 14, "[Línea #] Error 14: Falta el valor a asignar");

            gramatica.group("PFlot", "tokenFlot tokenIdentificador tokenAsignacion tokenNumeroEntero", true, 15, "[Línea #] Error 15: Falta el punto y coma");

            gramatica.group("PLogico", "tokenLogico tokenIdentificador (tokenComa tokenIdentificador)*", true, 16, "[Línea #] Error 16: Falta el punto y coma");
            gramatica.group("PLogico", "tokenLogico tokenIdentificador (tokenIdentificador)* tokenPuntocoma", true, 17, "[Línea #] Error 17: Falta una o más comas");

            gramatica.group("PLogico", "tokenLogico tokenIdentificador tokenAsignacion tokenVerdadero", true, 18, "[Línea #] Error 18: Falta el punto y coma");
            gramatica.group("PLogico", "tokenLogico tokenIdentificador tokenAsignacion tokenPuntocoma", true, 19, "[Línea #] Error 19: Falta el valor a asignar");

            gramatica.group("PLogico", "tokenLogico tokenIdentificador tokenAsignacion tokenFalso", true, 20, "[Línea #] Error 20: Falta el punto y coma");

            gramatica.group("PTexto", "tokenTexto tokenIdentificador", true, 21, "[Línea #] Error 21: Falta el punto y coma");

            gramatica.group("PTexto", "tokenTexto tokenIdentificador tokenAsignacion tokenCadena", true, 22, "[Línea #] Error 22: Falta el punto y coma");
            gramatica.group("PTexto", "tokenTexto tokenIdentificador tokenAsignacion tokenPuntocoma", true, 23, "[Línea #] Error 23: Falta el valor a asignar");

            gramatica.group("PDeclaracion", "tokenNum tokenIdentificador", true, 24, "[Línea #] Error 24: Falta el punto y coma");

            gramatica.group("PAsignacion", "tokenIdentificador tokenAsignacion (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante | tokenCadena | tokenVerdadero | tokenFalso)", true, 40, "[Línea #] Error 40: Falta el punto y coma");
            gramatica.group("PAsignacion", "tokenIdentificador tokenAsignacion tokenPuntocoma", true, 41, "[Línea #] Error 41: Falta el valor a asignar");
            gramatica.group("PAsignacion", "tokenAsignacion (tokenIdentificador | tokenNumeroEntero | tokenPuntoFlotante | tokenCadena | tokenVerdadero | tokenFalso) tokenPuntocoma", true, 41, "[Línea #] Error 41: Falta el identificador");

            gramatica.group("PAsignacion", "tokenIdentificador tokenAsignacion PLlamadaFuncion", true, 42, "[Línea #] Error 42: Falta el punto y coma");
            gramatica.group("PAsignacion", "tokenAsignacion PLlamadaFuncion", true, 42, "[Línea #] Error 42: Falta el identificador");
            gramatica.group("PAsignacion", "tokenIdentificador PLlamadaFuncion", true, 42, "[Línea #] Error 42: Falta el igual");

            gramatica.group("PLlamadaFuncion", "tokenIdentificador tokenParentesisInicio (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso) (tokenComa (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso))* tokenParentesisFin", true, 43, "[Línea #] Error 43: Falta el punto y coma");
            gramatica.group("PLlamadaFuncion", "tokenIdentificador (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso) (tokenComa (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso))* tokenParentesisFin tokenPuntocoma", true, 44, "[Línea #] Error 44: Falta el paréntesis de inicio");
            gramatica.group("PLlamadaFuncion", "tokenIdentificador tokenParentesisInicio (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso) (tokenComa (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso))* tokenPuntocoma", true, 45, "[Línea #] Error 45: Falta el paréntesis final");

            gramatica.group("PSalir", "tokenSalir", true, 46, "[Línea #] Error 46: Falta el punto y coma");

            gramatica.group("PParaInside", "PDeclaracion (tokenNot)? (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso) (tokenMenorQue | tokenMenorIgualQue | tokenIgualQue | tokenDiferenteDe | tokenMayorIgualQue | tokenMayorQue) (tokenNot)? (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso) tokenIdentificador (tokenIncremento | tokenDecremento)", true, 47, "[Línea #] Error 47: Falta el punto y coma");

            gramatica.group("si", "tokenIf (tokenNot)? (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso) (tokenMenorQue | tokenMenorIgualQue | tokenIgualQue | tokenDiferenteDe | tokenMayorIgualQue | tokenMayorQue) (tokenNot)? (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso) tokenParentesisFin tokenLlaveInicio (Sentencias)* tokenLlaveFin", true, 54, "[Línea #] Error 54: Falta paréntesis de inicio");
            gramatica.group("si", "tokenIf tokenParentesisInicio (tokenNot)? (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso) (tokenMenorQue | tokenMenorIgualQue | tokenIgualQue | tokenDiferenteDe | tokenMayorIgualQue | tokenMayorQue) (tokenNot)? (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso) tokenLlaveInicio (Sentencias)* tokenLlaveFin", true, 55, "[Línea #] Error 55: Falta paréntesis final");
            gramatica.group("si", "tokenIf tokenParentesisInicio (tokenNot)? (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso) (tokenMenorQue | tokenMenorIgualQue | tokenIgualQue | tokenDiferenteDe | tokenMayorIgualQue | tokenMayorQue) (tokenNot)? (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso) tokenParentesisFin (Sentencias)* tokenLlaveFin", true, 56, "[Línea #] Error 56: Falta llave de inicio");
            gramatica.group("si", "tokenIf tokenParentesisInicio (tokenNot)? (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso) (tokenMenorQue | tokenMenorIgualQue | tokenIgualQue | tokenDiferenteDe | tokenMayorIgualQue | tokenMayorQue) (tokenNot)? (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso) tokenParentesisFin tokenLlaveInicio (Sentencias)*", true, 57, "[Línea #] Error 57: Falta llave final");
            gramatica.group("si", "tokenParentesisInicio (tokenNot)? (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso) (tokenMenorQue | tokenMenorIgualQue | tokenIgualQue | tokenDiferenteDe | tokenMayorIgualQue | tokenMayorQue) (tokenNot)? (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso) tokenParentesisFin tokenLlaveInicio (Sentencias)* tokenLlaveFin", true, 57, "[Línea #] Error 57: Falta el si/si_no/final");

            gramatica.group("elseIf", "tokenElseIf (tokenNot)? (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso) (tokenMenorQue | tokenMenorIgualQue | tokenIgualQue | tokenDiferenteDe | tokenMayorIgualQue | tokenMayorQue) (tokenNot)? (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso) tokenParentesisFin tokenLlaveInicio (Sentencias | PSi)* tokenLlaveFin", true, 50, "[Línea #] Error 50: Falta paréntesis de inicio");
            gramatica.group("elseIf", "tokenElseIf tokenParentesisInicio (tokenNot)? (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso) (tokenMenorQue | tokenMenorIgualQue | tokenIgualQue | tokenDiferenteDe | tokenMayorIgualQue | tokenMayorQue) (tokenNot)? (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso) tokenLlaveInicio (Sentencias | PSi)* tokenLlaveFin", true, 51, "[Línea #] Error 51: Falta paréntesis final");
            gramatica.group("elseIf", "tokenElseIf tokenParentesisInicio (tokenNot)? (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso) (tokenMenorQue | tokenMenorIgualQue | tokenIgualQue | tokenDiferenteDe | tokenMayorIgualQue | tokenMayorQue) (tokenNot)? (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso) tokenParentesisFin (Sentencias | PSi)* tokenLlaveFin", true, 52, "[Línea #] Error 52: Falta llave de inicio");
            gramatica.group("elseIf", "tokenElseIf tokenParentesisInicio (tokenNot)? (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso) (tokenMenorQue | tokenMenorIgualQue | tokenIgualQue | tokenDiferenteDe | tokenMayorIgualQue | tokenMayorQue) (tokenNot)? (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso) tokenParentesisFin tokenLlaveInicio (Sentencias | PSi)*", true, 53, "[Línea #] Error 53: Falta llave final");
            gramatica.group("elseIf", "tokenParentesisInicio (tokenNot)? (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso) (tokenMenorQue | tokenMenorIgualQue | tokenIgualQue | tokenDiferenteDe | tokenMayorIgualQue | tokenMayorQue) (tokenNot)? (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso) tokenParentesisFin tokenLlaveInicio (Sentencias | PSi)* tokenLlaveFin", true, 53, "[Línea #] Error 53: Falta si_no");

            gramatica.group("else", "tokenElse (Sentencias)* tokenLlaveFin", true, 48, "[Línea #] Error 48: Falta llave de inicio");
            gramatica.group("else", "tokenElse tokenLlaveInicio (Sentencias)*", true, 49, "[Línea #] Error 49: Falta llave final");
            gramatica.group("else", "tokenLlaveInicio (Sentencias)* tokenLlaveFin", true, 49, "[Línea #] Error 49: Falta final");

            gramatica.group("PDefecto", "tokenDefecto (Sentencias)* PSalir", true, 58, "[Línea #] Error 58: Faltan dos puntos");
            gramatica.group("PDefecto", "tokenDosPuntos (Sentencias)* PSalir", true, 58, "[Línea #] Error 58: Faltan dos puntos");

            gramatica.group("PCaso", "tokenCaso (tokenNumeroEntero | tokenPuntoFlotante | tokenCadena | tokenVerdadero | tokenFalso) (Sentencias)* PSalir", true, 59, "[Línea #] Error 59: Faltan dos puntos");
            gramatica.group("PCaso", "tokenCaso tokenDosPuntos (Sentencias)* PSalir", true, 60, "[Línea #] Error 60: Falta el valor del caso");
            gramatica.group("PCaso", "tokenDosPuntos (tokenNumeroEntero | tokenPuntoFlotante | tokenCadena | tokenVerdadero | tokenFalso) (Sentencias)* PSalir", true, 60, "[Línea #] Error 60: Falta el caso");

            gramatica.group("PElegir", "tokenElegir tokenIdentificador tokenParentesisFin tokenLlaveInicio (PCaso)+ (PDefecto)? tokenLlaveFin", true, 61, "[Línea #] Error 61: Falta paréntesis de inicio");
            gramatica.group("PElegir", "tokenElegir tokenParentesisInicio tokenParentesisFin tokenLlaveInicio (PCaso)+ (PDefecto)? tokenLlaveFin", true, 62, "[Línea #] Error 62: Falta identificador");
            gramatica.group("PElegir", "tokenElegir tokenParentesisInicio tokenIdentificador tokenLlaveInicio (PCaso)+ (PDefecto)? tokenLlaveFin", true, 63, "[Línea #] Error 63: Falta paréntesis final");
            gramatica.group("PElegir", "tokenElegir tokenParentesisInicio tokenIdentificador tokenParentesisFin (PCaso)+ (PDefecto)? tokenLlaveFin", true, 64, "[Línea #] Error 64: Falta llave de inicio");
            gramatica.group("PElegir", "tokenElegir tokenParentesisInicio tokenIdentificador tokenParentesisFin tokenLlaveInicio (PCaso)+ (PDefecto)?", true, 65, "[Línea #] Error 65: Falta llave final");
            gramatica.group("PElegir", "tokenParentesisInicio tokenIdentificador tokenParentesisFin tokenLlaveInicio (PCaso)+ (PDefecto)? tokenLlaveFin", true, 65, "[Línea #] Error 65: Falta el elegir");

            gramatica.group("PMientras", "tokenMientras (tokenNot)? (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso) (tokenMenorQue | tokenMenorIgualQue | tokenIgualQue | tokenDiferenteDe | tokenMayorIgualQue | tokenMayorQue) (tokenNot)? (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso) tokenParentesisFin tokenLlaveInicio (Sentencias)* tokenLlaveFin", true, 66, "[Línea #] Error 66: Falta paréntesis de inicio");
            gramatica.group("PMientras", "tokenMientras tokenParentesisInicio (tokenNot)? (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso) (tokenMenorQue | tokenMenorIgualQue | tokenIgualQue | tokenDiferenteDe | tokenMayorIgualQue | tokenMayorQue) (tokenNot)? (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso) tokenLlaveInicio (Sentencias)* tokenLlaveFin", true, 67, "[Línea #] Error 67: Falta paréntesis final");
            gramatica.group("PMientras", "tokenMientras tokenParentesisInicio (tokenNot)? (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso) (tokenMenorQue | tokenMenorIgualQue | tokenIgualQue | tokenDiferenteDe | tokenMayorIgualQue | tokenMayorQue) (tokenNot)? (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso) tokenParentesisFin (Sentencias)* tokenLlaveFin", true, 68, "[Línea #] Error 68: Falta llave de inicio");
            gramatica.group("PMientras", "tokenMientras tokenParentesisInicio (tokenNot)? (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso) (tokenMenorQue | tokenMenorIgualQue | tokenIgualQue | tokenDiferenteDe | tokenMayorIgualQue | tokenMayorQue) (tokenNot)? (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso) tokenParentesisFin tokenLlaveInicio (Sentencias)*", true, 69, "[Línea #] Error 69: Falta llave final");
            gramatica.group("PMientras", "tokenParentesisInicio (tokenNot)? (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso) (tokenMenorQue | tokenMenorIgualQue | tokenIgualQue | tokenDiferenteDe | tokenMayorIgualQue | tokenMayorQue) (tokenNot)? (tokenIdentificador | tokenCadena | tokenNumeroEntero | tokenPuntoFlotante | tokenVerdadero | tokenFalso) tokenParentesisFin tokenLlaveInicio (Sentencias)* tokenLlaveFin", true, 69, "[Línea #] Error 69: Falta el mientras");

            gramatica.group("PPara", "tokenPara PParaInside tokenParentesisFin tokenLlaveInicio (Sentencias)* tokenLlaveFin", true, 70, "[Línea #] Error 70: Falta paréntesis de inicio");
            gramatica.group("PPara", "tokenPara tokenParentesisInicio PParaInside tokenLlaveInicio (Sentencias)* tokenLlaveFin", true, 71, "[Línea #] Error 71: Falta paréntesis final");
            gramatica.group("PPara", "tokenPara tokenParentesisInicio PParaInside tokenParentesisFin (Sentencias)* tokenLlaveFin", true, 72, "[Línea #] Error 72: Falta llave de inicio");
            gramatica.group("PPara", "tokenPara tokenParentesisInicio PParaInside tokenParentesisFin tokenLlaveInicio (Sentencias)*", true, 73, "[Línea #] Error 73: Falta llave final");
            gramatica.group("PPara", "tokenParentesisInicio PParaInside tokenParentesisFin tokenLlaveInicio (Sentencias)* tokenLlaveFin", true, 73, "[Línea #] Error 73: Falta el para");

            gramatica.group("DeclaracionFuncion", "tokenIdentificador tokenParentesisInicio ((tokenNulo | tokenNum | tokenFlot | tokenTexto | tokenLogico) tokenIdentificador)? (tokenComa (tokenNulo | tokenNum | tokenFlot | tokenTexto | tokenLogico) tokenIdentificador)* tokenParentesisFin tokenLlaveInicio (Sentencias)* tokenLlaveFin", true, 74, "[Línea #] Error 74: Falta tipo de dato que retorna la función");
            gramatica.group("DeclaracionFuncion", "(tokenNulo | tokenNum | tokenFlot | tokenTexto | tokenLogico) tokenParentesisInicio ((tokenNulo | tokenNum | tokenFlot | tokenTexto | tokenLogico) tokenIdentificador)? (tokenComa (tokenNulo | tokenNum | tokenFlot | tokenTexto | tokenLogico) tokenIdentificador)* tokenParentesisFin tokenLlaveInicio (Sentencias)* tokenLlaveFin", true, 75, "[Línea #] Error 75: Falta identificador");
            gramatica.group("DeclaracionFuncion", "(tokenNulo | tokenNum | tokenFlot | tokenTexto | tokenLogico) tokenIdentificador ((tokenNulo | tokenNum | tokenFlot | tokenTexto | tokenLogico) tokenIdentificador)? (tokenComa (tokenNulo | tokenNum | tokenFlot | tokenTexto | tokenLogico) tokenIdentificador)* tokenParentesisFin tokenLlaveInicio (Sentencias)* tokenLlaveFin", true, 76, "[Línea #] Error 76: Falta paréntesis de inicio");
            gramatica.group("DeclaracionFuncion", "(tokenNulo | tokenNum | tokenFlot | tokenTexto | tokenLogico) tokenIdentificador tokenParentesisInicio ((tokenNulo | tokenNum | tokenFlot | tokenTexto | tokenLogico) tokenIdentificador)? ((tokenNulo | tokenNum | tokenFlot | tokenTexto | tokenLogico) tokenIdentificador)* tokenParentesisFin tokenLlaveInicio (Sentencias)* tokenLlaveFin", true, 77, "[Línea #] Error 77: Falta una o más comas");
            gramatica.group("DeclaracionFuncion", "(tokenNulo | tokenNum | tokenFlot | tokenTexto | tokenLogico) tokenIdentificador tokenParentesisInicio ((tokenNulo | tokenNum | tokenFlot | tokenTexto | tokenLogico) tokenIdentificador)? (tokenComa (tokenNulo | tokenNum | tokenFlot | tokenTexto | tokenLogico) tokenIdentificador)* tokenLlaveInicio (Sentencias)* tokenLlaveFin", true, 78, "[Línea #] Error 78: Falta paréntesis final");
            gramatica.group("DeclaracionFuncion", "(tokenNulo | tokenNum | tokenFlot | tokenTexto | tokenLogico) tokenIdentificador tokenParentesisInicio ((tokenNulo | tokenNum | tokenFlot | tokenTexto | tokenLogico) tokenIdentificador)? (tokenComa (tokenNulo | tokenNum | tokenFlot | tokenTexto | tokenLogico) tokenIdentificador)* tokenParentesisFin (Sentencias)* tokenLlaveFin", true, 79, "[Línea #] Error 79: Falta llave de inicio");
            gramatica.group("DeclaracionFuncion", "(tokenNulo | tokenNum | tokenFlot | tokenTexto | tokenLogico) tokenIdentificador tokenParentesisInicio ((tokenNulo | tokenNum | tokenFlot | tokenTexto | tokenLogico) tokenIdentificador)? (tokenComa (tokenNulo | tokenNum | tokenFlot | tokenTexto | tokenLogico) tokenIdentificador)* tokenParentesisFin tokenLlaveInicio (Sentencias)*", true, 80, "[Línea #] Error 80: Falta llave final");
        });

        gramatica.show();
    }

    public void AnalisisSemantico() {
        System.out.println("\n========== ANÁLISIS SEMÁNTICO ==========");
        HashMap<String, ArrayList> TiposCompatibles = new HashMap<>();

        ArrayList<String> tokenNum = new ArrayList<>();
        tokenNum.add("tokenNumeroEntero");

        ArrayList<String> tokenFlot = new ArrayList<>();
        tokenFlot.add("tokenPuntoFlotante");
        tokenFlot.add("tokenNumeroEntero");

        ArrayList<String> tokenTexto = new ArrayList<>();
        tokenTexto.add("tokenCadena");

        ArrayList<String> tokenLogico = new ArrayList<>();
        tokenLogico.add("tokenVerdadero");
        tokenLogico.add("tokenFalso");

        TiposCompatibles.put("num", tokenNum);
        TiposCompatibles.put("flot", tokenFlot);
        TiposCompatibles.put("texto", tokenTexto);
        TiposCompatibles.put("logico", tokenLogico);

        for (int a = 0; a < idDeclaracion.size(); a++) {
            Production id = idDeclaracion.get(a);
            if(a == 32) {
                System.out.println("stop");
            }
//            System.out.println(id.lexemeRank(0, -1)); // Imprime la instrucción completa que encontró (del caracter 0 hasta el último (0, -1))
//            System.out.println(id.lexicalCompRank(0, id.getSizeTokens() - 1)); // Imprime la regla usada en la instrucción

            int i = 1, nextEndpoint = 0;
            while (true) {
                if (i >= id.getSizeTokens()) {
                    break;
                }
                if (id.lexemeRank(i + 1).equals("=")) { // Si tiene una asignación
                    for (int j = i; j < id.getSizeTokens(); j++) {
                        if (id.lexemeRank(j).equals(",") || id.lexemeRank(j).equals(";")) {
                            nextEndpoint = j;
                            break;
                        }
                    }
                    if (tablaSimbolos.get(id.lexemeRank(i)) == null) {// Si NO está en la tabla de símbolos
                        ArrayList tiposCompatiblesActuales = TiposCompatibles.get(id.lexicalCompRank(0).substring(5).toLowerCase());
                        boolean encontrado = false;
                        for (int j = 0; j < tiposCompatiblesActuales.size(); j++) {
                            if (tiposCompatiblesActuales.get(j).equals(id.lexicalCompRank(i + 2, nextEndpoint - 1))) { // Si son compatibles los tipos
                                Simbolo simb = new Simbolo(id.lexemeRank(0), id.lexemeRank(i), id.lexemeRank(i + 2, nextEndpoint - 1), "var");
                                tablaSimbolos.put(simb.getIdent(), simb);
                                encontrado = true;
                                break;
                            }
                        }
                        if (!encontrado) {
                            boolean compatible = false;
                            System.out.println(id.lexemeRank(0, -1)); // Imprime la instrucción completa que encontró (del caracter 0 hasta el último (0, -1))
                            System.out.println(id.lexicalCompRank(0, id.getSizeTokens() - 1)); // Imprime la regla usada en la instrucción
                            if (id.lexemeRank(0).equals("num") || id.lexemeRank(0).equals("flot")) {
                                compatible = true;
                                System.out.println("======= TOKENS DECLARACION =============");
                                for (int k = 3; k < nextEndpoint; k++) {
                                    String tokenActual = id.lexicalCompRank(k);
                                    System.out.println(tokenActual + " - " + id.lexemeRank(k));
                                    if (!tokenActual.equals("tokenParentesisInicio") && !tokenActual.equals("tokenParentesisFin") && !tokenActual.equals("tokenNumeroEntero") && !tokenActual.equals("tokenMas") && !tokenActual.equals("tokenMenos") && !tokenActual.equals("tokenMultiplicacion") && !tokenActual.equals("tokenDivision") && !tokenActual.equals("tokenModulo") && !tokenActual.equals("tokenIdentificador")) {
                                        if (tokenActual.equals("tokenPuntoFlotante") && id.lexemeRank(0).equals("flot")) {

                                        } else {
                                            System.out.println("----- Token no compatible: " + tokenActual);
                                            gestionErrores.add(new ErrorLSSL(81, "[Línea #] Error semántico {}: valor no compatible con el tipo de dato que fue declarada la variable " + id.lexemeRank(i), id, true));
                                            compatible = false;
                                            break;
                                        }
                                    }
                                    // Si existe una variable con un tipo de dato no compatible en la asignación...
                                    if (tokenActual.equals("tokenIdentificador")) { // Si es una variable en la expresion
                                        if (tablaSimbolos.get(id.lexemeRank(k)) == null) { // Si no está declarada
                                            gestionErrores.add(new ErrorLSSL(84, "[Línea #] Error semántico {}: La variable " + id.lexemeRank(k) + " NO ha sido declarada previamente (ID 1)", id, true));
                                        } else if (!tablaSimbolos.get(id.lexemeRank(k)).getTipo().equals("num")) {
                                            if (tablaSimbolos.get(id.lexemeRank(k)).getTipo().equals("flot") && id.lexemeRank(0).equals("flot")) {

                                            } else {
                                                gestionErrores.add(new ErrorLSSL(83, "[Línea #] Error semántico {}: valor no compatible (" + id.lexemeRank(k) + ") con el tipo de dato que fue declarada la variable " + id.lexemeRank(0), id, true));
                                                compatible = false;
                                                break;
                                            }
                                        }
                                    }
                                }
                            } else if (id.lexemeRank(0).equals("logico")) {
                                compatible = true;
                            }

                            if (compatible) {
                                Simbolo simb = new Simbolo(id.lexemeRank(0), id.lexemeRank(i), id.lexemeRank(i + 2, nextEndpoint - 1), "var");
                                tablaSimbolos.put(simb.getIdent(), simb);
                            }
                        }
                    } else {
                        gestionErrores.add(new ErrorLSSL(82, "[Línea #] Error semántico {}: La variable " + id.lexemeRank(i) + " ya ha sido declarada previamente", id, true));
                    }
                    i = nextEndpoint + 1;
                } else { // Si NO tiene asignación
                    if (tablaSimbolos.get(id.lexemeRank(i)) == null) { // Si NO está en la tabla de símbolos
                        Simbolo simb = new Simbolo(id.lexemeRank(0), id.lexemeRank(i), null, "var");
                        tablaSimbolos.put(simb.getIdent(), simb);
                    } else {
                        gestionErrores.add(new ErrorLSSL(82, "[Línea #] Error semántico {}: La variable " + id.lexemeRank(i) + " ya ha sido declarada previamente", id, true));
                    }
                    i += 2;
                }
            }
        }

        for (int a = 0; a < idAsignacion.size(); a++) {
            Production id = idAsignacion.get(a);//            System.out.println(id.lexemeRank(0, -1)); // Imprime la instrucción completa que encontró (del caracter 0 hasta el último (0, -1))
//            System.out.println(id.lexicalCompRank(0, id.getSizeTokens() - 1)); // Imprime la regla usada en la instrucción

            if (tablaSimbolos.get(id.lexemeRank(0)) != null) { // Si YA está en la tabla de símbolos
                ArrayList tiposCompatiblesActuales = TiposCompatibles.get(tablaSimbolos.get(id.lexemeRank(0)).getTipo());
                System.out.println("Tipo de la variable: " + tablaSimbolos.get(id.lexemeRank(0)).getTipo());
                System.out.println("Es compatible con: " + TiposCompatibles.get(tablaSimbolos.get(id.lexemeRank(0)).getTipo()));
                boolean encontrado = false;
                for (int j = 0; j < tiposCompatiblesActuales.size(); j++) {
                    if (tiposCompatiblesActuales.get(j).equals(id.lexicalCompRank(2, id.getSizeTokens() - 2))) { // Si son compatibles los tipos
                        tablaSimbolos.get(id.lexemeRank(0)).setValor(id.lexemeRank(2, id.getSizeTokens() - 2));
                        encontrado = true;
                        break;
                    }
                }
                if (!encontrado) {
                    boolean compatible = false;
//                    System.out.println(id.lexemeRank(0, -1)); // Imprime la instrucción completa que encontró (del caracter 0 hasta el último (0, -1))
//                    System.out.println(id.lexicalCompRank(0, id.getSizeTokens() - 1)); // Imprime la regla usada en la instrucción
                    if (tablaSimbolos.get(id.lexemeRank(0)).getTipo().equals("num") || tablaSimbolos.get(id.lexemeRank(0)).getTipo().equals("flot")) {
                        compatible = true;
                        System.out.println("======= TOKENS ASIGNACION =============");
                        for (int k = 2; k < id.getSizeTokens() - 1; k++) {
                            String tokenActual = id.lexicalCompRank(k);
                            System.out.println(tokenActual + " - " + id.lexemeRank(k));
                            // Si existe un token no compatible en la expresión de la asignación...
                            if (!tokenActual.equals("tokenParentesisInicio") && !tokenActual.equals("tokenParentesisFin") && !tokenActual.equals("tokenNumeroEntero") && !tokenActual.equals("tokenMas") && !tokenActual.equals("tokenMenos") && !tokenActual.equals("tokenMultiplicacion") && !tokenActual.equals("tokenDivision") && !tokenActual.equals("tokenModulo") && !tokenActual.equals("tokenIdentificador")) {
                                if (tokenActual.equals("tokenPuntoFlotante") && tablaSimbolos.get(id.lexemeRank(0)).getTipo().equals("flot")) {

                                } else {
                                    System.out.println("----- Token no compatible: " + tokenActual);
                                    gestionErrores.add(new ErrorLSSL(83, "[Línea #] Error semántico {}: valor no compatible con el tipo de dato que fue declarada la variable " + id.lexemeRank(0), id, true));
                                    compatible = false;
                                    break;
                                }
                            }
                            // Si existe una variable con un tipo de dato no compatible en la asignación...
                            if (tokenActual.equals("tokenIdentificador")) { // Si es una variable en la expresion
                                if (tablaSimbolos.get(id.lexemeRank(k)) == null) { // Si no está declarada
                                    gestionErrores.add(new ErrorLSSL(84, "[Línea #] Error semántico {}: La variable " + id.lexemeRank(k) + " NO ha sido declarada previamente (ID 2)", id, true));
                                } else if (!tablaSimbolos.get(id.lexemeRank(k)).getTipo().equals("num")) {
                                    if (tablaSimbolos.get(id.lexemeRank(k)).getTipo().equals("flot") && tablaSimbolos.get(id.lexemeRank(0)).getTipo().equals("flot")) {

                                    } else {
                                        gestionErrores.add(new ErrorLSSL(83, "[Línea #] Error semántico {}: valor no compatible (" + id.lexemeRank(k) + ") con el tipo de dato que fue declarada la variable " + id.lexemeRank(0), id, true));
                                        compatible = false;
                                        break;
                                    }
                                }
                            }
                        }
                    } else if (tablaSimbolos.get(id.lexemeRank(0)).getTipo().equals("logico")) {
                        compatible = true;
                    }
                    
                    if (compatible) {
                        tablaSimbolos.get(id.lexemeRank(0)).setValor(id.lexemeRank(2, id.getSizeTokens() - 2));
                    }
                }
            } else {
                gestionErrores.add(new ErrorLSSL(84, "[Línea #] Error semántico {}: La variable " + id.lexemeRank(0) + " NO ha sido declarada previamente (ID 3)", id, true));
            }
        }

        for (Production id : idSentencia) {
            System.out.println("---------- " + id.getName() + " ----------");
            System.out.println(id.lexemeRank(0, -1)); // Imprime la instrucción completa que encontró (del caracter 0 hasta el último (0, -1))
            System.out.println(id.lexicalCompRank(0, id.getSizeTokens() - 1)); // Imprime la regla usada en la instrucción

            switch (id.getName()) {
                case "PDeclaracionFuncion":
                    // Ignora las funciones de momento...
                    break;
                case "PLlamadaFuncion":
                    // Ignora el nombre de la función, de momento
                    for (int i = 1; i < id.getSizeTokens() - 1; i++) {
                        if (id.lexicalCompRank(i).equals("tokenIdentificador")) {
                            if (tablaSimbolos.get(id.lexemeRank(i)) == null) { // Si no está en la tabla de símbolos...
                                gestionErrores.add(new ErrorLSSL(85, "[Línea #] Error semántico {}: La variable " + id.lexemeRank(i) + " NO ha sido declarada previamente (ID 4)", id, true));
                            }
                        }
                    }
                    break;
                default:
                    for (int i = 0; i < id.getSizeTokens() - 1; i++) {
                        if (id.lexicalCompRank(i).equals("tokenIdentificador")) {
                            if (tablaSimbolos.get(id.lexemeRank(i)) == null) { // Si no está en la tabla de símbolos...
                                gestionErrores.add(new ErrorLSSL(85, "[Línea #] Error semántico {}: La variable " + id.lexemeRank(i) + " NO ha sido declarada previamente (ID 5)", id, true));
                            }
                        }
                    }
                    break;
            }
        }

        tablaSimbolos.forEach((ident, simb) -> {
            Object[] rowData = new Object[]{simb.getTipo(), simb.getIdent(), simb.getValor(), simb.getVarconst()};
            Functions.addRowDataInTable(tabladeSimbolos, rowData);
        });
    }

    public void ConversionCodigoIntermedio() {
        System.out.println("\n========== CONVERSIÓN CÓDIGO INTERMEDIO ==========");
        //System.out.println(idProgramaCompleto.get(0).lexemeRank(0, -1));
        //System.out.println(idProgramaCompleto.get(0).lexicalCompRank(0, -1));

        //System.out.println(filepaths[jTabbedPane1.getSelectedIndex()]);
        gen3d.crearArchivoCodigo3D(filepaths[jTabbedPane1.getSelectedIndex()]);
        tokens = idProgramaCompleto.get(0);
        tokenActual = 0;
        GeneracionCodigoIntermedio(null);
        gen3d.cerrarArchivoCodigo3D();
        resultadosdeCompilacion.append("\nConversión a código intermedio completada");
    }

    public void GeneracionCodigoIntermedio(String tokenFinal) {
        while (tokenActual < tokens.getSizeTokens()) {
            if (tokenFinal != null) {
                if (tokens.lexemeRank(tokenActual).equals(tokenFinal)) {
                    return;
                }
            }
            switch (tokens.lexicalCompRank(tokenActual)) {
                case "tokenTexto":
                case "tokenLogico":
                case "tokenNum":
                case "tokenFlot":
                    if(tokens.lexicalCompRank(tokenActual + 2).equals("tokenPuntocoma") || tokens.lexicalCompRank(tokenActual + 2).equals("tokenComa")) {
                        gen3d.gc("DECLARACION", "", "", tokens.lexemeRank(tokenActual, tokenActual + 1));
                        tokenActual += 2;
                    } else {
                        tokenActual++;
                    }
                    break;
                case "tokenAsignacionSuma":
                case "tokenAsignacionResta":
                case "tokenAsignacionMultiplicacion":
                case "tokenAsignacionDivision":
                case "tokenAsignacion": // Si es una asignación...
                    ArrayList<String> asigOper = new ArrayList<String>();
                    asigOper.add("+=");
                    asigOper.add("-=");
                    asigOper.add("*=");
                    asigOper.add("/=");

                    // Declarar la variable si no lo está
                    if(tablaSimbolos.get(tokens.lexemeRank(tokenActual - 1)) == null) {
                        gen3d.gc("DECLARACION", "", "", tokens.lexemeRank(tokenActual - 2, tokenActual - 1));
                        System.out.println("Variable: " + tablaSimbolos.get(tokens.lexemeRank(tokenActual - 1)).getIdent());
                    }
                    
                    // Si es una asignación simple, escribir directamente al archivo
                    if ((tokens.lexemeRank(tokenActual + 2).equals(";") || tokens.lexemeRank(tokenActual + 2).equals(",")) && !asigOper.contains(tokens.lexemeRank(tokenActual))) {
                        if (tokens.lexicalCompRank(tokenActual + 1).equals("tokenVerdadero")) {
                            gen3d.gc(tokens.lexemeRank(tokenActual), "1", tokens.lexemeRank(tokenActual + 3), tokens.lexemeRank(tokenActual - 1));
                        } else if (tokens.lexicalCompRank(tokenActual + 1).equals("tokenFalso")) {
                            gen3d.gc(tokens.lexemeRank(tokenActual), "0", tokens.lexemeRank(tokenActual + 3), tokens.lexemeRank(tokenActual - 1));
                        } else {
                            gen3d.gc(tokens.lexemeRank(tokenActual), tokens.lexemeRank(tokenActual + 1), tokens.lexemeRank(tokenActual + 3), tokens.lexemeRank(tokenActual - 1));
                        }
                        int posComa = posSigToken(tokens, tokenActual, "tokenComa");
                        int posPuntocoma = posSigToken(tokens, tokenActual, "tokenPuntocoma");
                        if (posComa <= posPuntocoma && posComa != -1) {
                            tokenActual = posComa;
                        } else {
                            tokenActual = posPuntocoma - 1;
                        }
                    } else { // Si es una asginación compleja, o con asigOper, usar posfija y escribir al archivo
                        String expresion = tokens.lexemeRank(tokenActual + 1, posSigToken(tokens, tokenActual, "tokenPuntocoma") - 2);
                        String etFinal = gen3d.nuevaEtiq();

                        if (expresion.contains("<")
                                || expresion.contains(">")
                                || expresion.contains("<=")
                                || expresion.contains(">=")
                                || expresion.contains("==")
                                || expresion.contains("!=")) {

                            ArrayList<String> et = procesarExpresion(expresion);
                            gen3d.gc("LABEL", "", "", et.get(0));
                            gen3d.gc("=", "1", "", tokens.lexemeRank(tokenActual - 1));
                            gen3d.gc("GOTO", "", "", etFinal);
                            gen3d.gc("LABEL", "", "", et.get(1));
                            gen3d.gc("=", "0", "", tokens.lexemeRank(tokenActual - 1));
                            gen3d.gc("GOTO", "", "", etFinal);
                            gen3d.gc("LABEL", "", "", etFinal);

                            int posComa = posSigToken(tokens, tokenActual, "tokenComa");
                            int posPuntocoma = posSigToken(tokens, tokenActual, "tokenPuntocoma");
                            if (posComa <= posPuntocoma && posComa != -1) {
                                tokenActual = posComa;
                            } else {
                                tokenActual = posPuntocoma - 1;
                            }
                        } else {
                            ArrayList<String> infija = new ArrayList<>();

                            switch (tokens.lexemeRank(tokenActual)) {
                                case "=":
                                    infija.add(tokens.lexemeRank(tokenActual - 1));
                                    infija.add("=");
                                    break;
                                case "+=":
                                    infija.add(tokens.lexemeRank(tokenActual - 1));
                                    infija.add("=");
                                    infija.add(tokens.lexemeRank(tokenActual - 1));
                                    infija.add("+");
                                    break;
                                case "-=":
                                    infija.add(tokens.lexemeRank(tokenActual - 1));
                                    infija.add("=");
                                    infija.add(tokens.lexemeRank(tokenActual - 1));
                                    infija.add("-");
                                    break;
                                case "*=":
                                    infija.add(tokens.lexemeRank(tokenActual - 1));
                                    infija.add("=");
                                    infija.add(tokens.lexemeRank(tokenActual - 1));
                                    infija.add("*");
                                    break;
                                case "/=":
                                    infija.add(tokens.lexemeRank(tokenActual - 1));
                                    infija.add("=");
                                    infija.add(tokens.lexemeRank(tokenActual - 1));
                                    infija.add("/");
                                    break;
                            }
                            tokenActual++;
                            while (!tokens.lexemeRank(tokenActual).equals(";")) {
                                infija.add(tokens.lexemeRank(tokenActual));
                                tokenActual++;
                            }
                            tokenActual++;
                            System.out.println("Expresión infija: " + infija);
                            ArrayList<String> posfija = InfijaAPosfija(infija);
                            System.out.println("Expresión posfija: " + posfija);
                            posfija3D(posfija);
                        }
                    }
                    break;
                case "tokenEscribir":
                    String[] contenido = tokens.lexemeRank(tokenActual + 2, posSigToken(tokens, tokenActual, "tokenPuntocoma") - 3).split("\\+");

                    for (int i = 0; i < contenido.length; i++) {
                        contenido[i] = contenido[i].trim();
                    }

                    for (int i = 0; i < contenido.length; i++) {
                        gen3d.gc(tokens.lexemeRank(tokenActual), "", "", contenido[i]);
                    }
                    tokenActual++;
                    break;
                case "tokenEscribirLinea":
                    String[] contenido2 = tokens.lexemeRank(tokenActual + 2, posSigToken(tokens, tokenActual, "tokenPuntocoma") - 3).split("\\+");

                    for (int i = 0; i < contenido2.length; i++) {
                        contenido2[i] = contenido2[i].trim();
                    }

                    for (int i = 0; i < contenido2.length - 1; i++) {
                        gen3d.gc("escribir", "", "", contenido2[i]);
                    }
                    gen3d.gc("escribirLinea", "", "", contenido2[contenido2.length - 1]);
                    tokenActual++;
                    break;
                case "tokenIf":
                    ArrayList<ArrayList<String>> etiquetas = new ArrayList<>();
                    ArrayList<String> condiciones = new ArrayList<>();
                    String etiqElse = gen3d.nuevaEtiq();
                    String etiqFinal = gen3d.nuevaEtiq();

                    condiciones.add(tokens.lexemeRank(tokenActual + 2, posSigToken(tokens, tokenActual, "tokenLlaveInicio") - 3));
                    //System.out.println("Agregando etiqueta principal if: " + etiquetas.get(etiquetas.size() - 1));

                    int indiceElse = posSigLlave(tokens, posSigToken(tokens, tokenActual, "tokenLlaveInicio")) + 1;
                    boolean tieneElse = false;
                    while (true) { // Deja indiceElse en el sig. de la llave fin
                        // Todos los else if, en caso de haber
                        System.out.println("Revisando token: " + tokens.lexemeRank(indiceElse));
                        if (tokens.lexicalCompRank(indiceElse).equals("tokenElseIf")) {
                            //System.out.println("Agregando etiqueta else if: " + etiquetas.get(etiquetas.size() - 1));
                            condiciones.add(tokens.lexemeRank(indiceElse + 2, posSigToken(tokens, indiceElse, "tokenLlaveInicio") - 3));
                            indiceElse = posSigLlave(tokens, posSigToken(tokens, indiceElse, "tokenLlaveInicio")) + 1;
                            // Caso else, en caso de haber
                        } else if (tokens.lexicalCompRank(indiceElse).equals("tokenElse")) {
                            tieneElse = true;
                            indiceElse = posSigLlave(tokens, posSigToken(tokens, indiceElse, "tokenLlaveInicio")) + 1;
                        } else { // En caso de que no haya else if ni else
                            //etiquetas.add(gen3d.nuevaEtiq());
                            //System.out.println("Agregando etiqueta después del if: " + etiquetas.get(etiquetas.size() - 1));
                            break;
                        }
                    }

                    // ArrayList bidimensional para almacenar las etiquetas verdadero, falso y final de cada condición
                    for (int i = 0; i < condiciones.size(); i++) {
                        etiquetas.add(procesarExpresion(condiciones.get(i)));
                        gen3d.gc("LABEL", "", "", etiquetas.get(i).get(1));
                    }
                    System.out.println("Tiene Else: " + tieneElse);
                    System.out.println(etiquetas);
                    System.out.println("Etiqueta Else: " + etiqElse);
                    System.out.println("Etiqueta Final: " + etiqFinal);

                    if (tieneElse) {
                        gen3d.gc("GOTO", "", "", etiqElse); // Si tiene else, ir
                    } else {
                        gen3d.gc("GOTO", "", "", etiqFinal); // Si no, ir al final del if
                    }
//
                    // Casos verdaderos para cada condición del IF
                    for (int i = 0; i < condiciones.size(); i++) {
                        gen3d.gc("LABEL", "", "", etiquetas.get(i).get(0));
                        tokenActual = posSigToken(tokens, tokenActual, "tokenLlaveInicio");
                        GeneracionCodigoIntermedio("}");
                        tokenActual++;
                        gen3d.gc("GOTO", "", "", etiqFinal);
                    }

                    if (tieneElse) {
                        gen3d.gc("LABEL", "", "", etiqElse);
                        tokenActual = posSigToken(tokens, tokenActual, "tokenLlaveInicio");
                        GeneracionCodigoIntermedio("}");
                        tokenActual++;
                        gen3d.gc("GOTO", "", "", etiqFinal);
                    }
                    gen3d.gc("LABEL", "", "", etiqFinal);
                    break;
                case "tokenLeer":
                    gen3d.gc(tokens.lexemeRank(tokenActual), "", "", tokens.lexemeRank(tokenActual + 2, posSigToken(tokens, tokenActual, "tokenPuntocoma") - 3));
                    tokenActual++;
                    break;
                case "tokenElegir":
                    String Lx = gen3d.nuevaEtiq();
                    String Lfin = gen3d.nuevaEtiq();
                    String Ldef = "Ldef";

                    gen3d.gc("GOTO", "", "", Lx);
                    ArrayList<String> etiquetas2 = new ArrayList<>();
                    ArrayList<String> casos = new ArrayList<>();
                    String variable = tokens.lexemeRank(posSigToken(tokens, tokenActual, "tokenIdentificador") - 1);

                    int indiceCaso = tokenActual;
                    while (true) {
                        indiceCaso = posSigToken(tokens, indiceCaso, "tokenCaso");
                        if (indiceCaso < 0) {
                            break;
                        }
                        etiquetas2.add(gen3d.nuevaEtiq());
                        indiceCaso++;
                    }

                    int i = 0;
                    while (true) {
                        int posSigTokenCaso = posSigToken(tokens, tokenActual, "tokenCaso");
                        if (posSigTokenCaso < 0) {
                            break;
                        }
                        if (tokens.lexicalCompRank(posSigTokenCaso).equals("tokenVerdadero")) {
                            casos.add("1");
                        } else if (tokens.lexicalCompRank(posSigTokenCaso).equals("tokenFalso")) {
                            casos.add("0");
                        } else {
                            casos.add(tokens.lexemeRank(posSigTokenCaso));
                        }
                        tokenActual = posSigTokenCaso + 2;
                        gen3d.gc("LABEL", "", "", etiquetas2.get(i));
                        GeneracionCodigoIntermedio("salir");
                        gen3d.gc("GOTO", "", "", Lfin);
                        tokenActual += 2;
                        i++;
                    }

                    int posSigTokenDefecto = posSigToken(tokens, tokenActual, "tokenDefecto");
                    int posSigLlave = posSigLlave(tokens, tokenActual);

                    // Si tiene defecto
                    boolean tieneDefecto = false;
                    if (posSigTokenDefecto <= posSigLlave && posSigTokenDefecto >= 0) {
                        tieneDefecto = true;
                        Ldef = gen3d.nuevaEtiq();
                        gen3d.gc("LABEL", "", "", Ldef);
                        GeneracionCodigoIntermedio("salir");
                        gen3d.gc("GOTO", "", "", Lfin);
                    }
                    gen3d.gc("LABEL", "", "", Lx);
                    for (int j = 0; j < casos.size(); j++) {
                        gen3d.gc("IF", variable + " == " + casos.get(j), "", etiquetas2.get(j));
                    }
                    if (tieneDefecto) {
                        gen3d.gc("GOTO", "", "", Ldef);
                    }
                    gen3d.gc("LABEL", "", "", Lfin);
                    break;
                case "tokenMientras":
                    String LretornoMientras = gen3d.nuevaEtiq();
                    //String LvMientras = gen3d.nuevaEtiq();
                    //String LfMientras = gen3d.nuevaEtiq();
                    String LevaluarMientras = gen3d.nuevaEtiq();
                    tokenActual += 2;
                    String condicionMientras = tokens.lexemeRank(tokenActual, posSigToken(tokens, tokenActual, "tokenLlaveInicio") - 3);

                    gen3d.gc("LABEL", "", "", LretornoMientras);
                    //gen3d.gc("IF", condicionMientras, "", LvMientras);
                    //gen3d.gc("GOTO", "", "", LfMientras);
                    ArrayList<String> etiquetasMientras = procesarExpresion(condicionMientras);
                    //gen3d.gc("GOTO", "", "", etiquetasMientras.get(1));
                    gen3d.gc("LABEL", "", "", etiquetasMientras.get(0));

                    tokenActual = posSigToken(tokens, tokenActual, "tokenLlaveInicio");
                    GeneracionCodigoIntermedio("}");
                    gen3d.gc("GOTO", "", "", LretornoMientras);
                    gen3d.gc("LABEL", "", "", etiquetasMientras.get(1));
                    tokenActual++;
                    break;
                case "tokenPara":
                    tokenActual += 2;
                    GeneracionCodigoIntermedio(";");
                    tokenActual++;
                    String Lregreso = gen3d.nuevaEtiq();
                    //String Lv = gen3d.nuevaEtiq();
                    //String Lf = gen3d.nuevaEtiq();
                    String Lactualizar = gen3d.nuevaEtiq();
                    String condicion = tokens.lexemeRank(tokenActual, posSigToken(tokens, tokenActual, "tokenPuntocoma") - 2);

                    gen3d.gc("LABEL", "", "", Lregreso);
                    //gen3d.gc("IF", condicion, "", Lv);
                    //gen3d.gc("GOTO", "", "", Lf);
                    ArrayList<String> etiquetasPara = procesarExpresion(condicion);
                    //gen3d.gc("GOTO", "", "", etiquetasPara.get(1));

                    gen3d.gc("LABEL", "", "", Lactualizar);
                    tokenActual = posSigToken(tokens, tokenActual, "tokenPuntocoma");
                    GeneracionCodigoIntermedio(")");
                    tokenActual += 2;
                    gen3d.gc("GOTO", "", "", Lregreso);
                    gen3d.gc("LABEL", "", "", etiquetasPara.get(0));
                    GeneracionCodigoIntermedio("}");
                    gen3d.gc("GOTO", "", "", Lactualizar);
                    gen3d.gc("LABEL", "", "", etiquetasPara.get(1));
                    tokenActual++;
                    break;
                case "tokenIncremento":
                    String etiq = gen3d.nuevaTemp();
                    gen3d.gc("++", tokens.lexemeRank(tokenActual - 1), etiq, "");
                    tokenActual++;
                    break;
                case "tokenDecremento":
                    String etiq2 = gen3d.nuevaTemp();
                    gen3d.gc("--", tokens.lexemeRank(tokenActual - 1), etiq2, "");
                    tokenActual++;
                    break;
                default:
                    tokenActual++;
                    break;
            }
        }
    }

    public void ConversionCodigoEnsamblador() {
        tokenActual = 0;
        Functions.clearDataInTable(tabladeSimbolos);
        tablaSimbolos.clear();
        resultadosdeCompilacion.append("\n\nGenerando código ensamblador...");
        GeneracionCodigoASM(null);
        genASM.convertirDeclaracionesASM(tablaSimbolos);
        //mostrarTablaSimbolos();
        genASM.crearArchivoCodigoASM(filepaths[jTabbedPane1.getSelectedIndex()]);
        //genASM.guardarEncabezadoASM();
        genASM.guardarDeclaracionesASM();
        genASM.guardarCuerpoASM();
        //genASM.guardarFinalASM();
        genASM.cerrarArchivoCodigoASM();
        resultadosdeCompilacion.append("\n\nConversión a código intermedio completada");
    }

    public void GeneracionCodigoASM(String tokenFinal) {
        while (tokenActual < tokens.getSizeTokens()) {
            if (tokenFinal != null) {
                if (tokens.lexemeRank(tokenActual).equals(tokenFinal)) {
                    return;
                }
            }
            switch (tokens.lexicalCompRank(tokenActual)) {
                case "escribir":
                case "escribirLinea":
                    if (tokens.lexicalCompRank(tokenActual + 2).equals("tokenIdentificador")) {
                        if (tablaSimbolos.get(tokens.lexemeRank(tokenActual + 2)).isTipoNumeric()) //es un tipo numerico
                        {
                            genASM.CuerpoTemporalASM(tokens.lexicalCompRank(tokenActual) + "_NUMERO", "", "", tokens.lexemeRank(tokenActual + 2));
                        } else //es un tipo cadena    
                        {
                            genASM.CuerpoTemporalASM(tokens.lexicalCompRank(tokenActual) + "_CADENA", "", "", tokens.lexemeRank(tokenActual + 2));
                        }
                    } //generar una variable temporal, asociarle el valor del parametro de writeln o write
                    //e insertar la declaracion en ensamblador acorde con el tipo de dato del parametro
                    else //el valor a mostrar es de caracteres (directo)
                    if (tokens.lexicalCompRank(tokenActual + 2).equals("tokenCadena")) {
                        varTemp = genASM.nuevaTemp(); //se genera un identificador temporal para declarar la cadena a mostrar
                        //Se rellena la estructura del simbolo (identificador)
                        Simbolo simb = insertarIdentificador(varTemp, tokens.lexemeRank(tokenActual + 2), "texto", "var");
                        //agregar en la seccion de declaracion de ensamblador la variable varTemp con su valor
                        genASM.CuerpoTemporalASM(tokens.lexicalCompRank(tokenActual) + "_CADENA", "", "", simb.getIdent());
                    } // else, este caso sería un valor directo numerico
                    else {
                        // pendiente...
                    }
                    tokenActual = posSigToken(tokens, tokenActual, "PUNTOCOMA");
                    break;
                default:
                    tokenActual++;
                    break;
            }
        }
    }

    public Simbolo insertarIdentificador(String ident, String valor, String tipo, String varconst) {
        Simbolo simb = new Simbolo(tipo, ident, valor, "var");
        tablaSimbolos.put(ident, simb);
        return simb;
    }

    /**
     * Punto de entrada público para procesar una expresión booleana
     * (posiblemente compleja) y generar el código de tres direcciones (3D) para
     * su evaluación de flujo de control. Configura las etiquetas finales de
     * verdadero/falso para toda la expresión. Ahora invoca a la versión
     * recursiva que soporta expresiones aritméticas internas.
     *
     * @param expresion La cadena de la expresión booleana (ej., "((calif1 >=
     * calif2) yy (prom >= 70)) oo (p == 1)" o "x <= (y+1)*2"). @retu rn Un
     * ArrayList<String> conteniendo las etiquetas [VerdaderaFinal, FalsaFinal,
     * Fin].
     */
    public ArrayList<String> procesarExpresion(String expresion) {

        if (expresion == null || expresion.trim().isEmpty()) {
            System.err.println("Error: Expresión vacía o nula proporcionada en procesarExpresion.");
            // Opcionalmente, generar un marcador de error o comportamiento por defecto en 3AC
            // gen3d.out.println("// Error: Expresión vacía en procesarExpresion");
            return new ArrayList<String>(); // Retorna lista vacía o manejo de error apropiado
        }

        // Etiquetas finales para el resultado de toda la expresión
        String etiquetaVerdaderaFinal = gen3d.nuevaEtiq();
        String etiquetaFalsaFinal = gen3d.nuevaEtiq();
        // Etiqueta a la que saltar después de que se maneje el caso verdadero o falso (opcional, depende del uso)
        String etiquetaFin = gen3d.nuevaEtiq(); // Puede no ser necesaria si el flujo continúa naturalmente

        // Mensaje de depuración (opcional)
        // gen3d.out.println("\n// ---- Inicio de evaluación para: " + expresion + " ----");
        // gen3d.out.println("// VFinal=" + etiquetaVerdaderaFinal + ", FFinal=" + etiquetaFalsaFinal);
        // Inicia el procesamiento recursivo.
        // La función recursiva generará código que finalmente salta a
        // etiquetaVerdaderaFinal o etiquetaFalsaFinal.
        procesarExpresionRecursivo(expresion.trim(), etiquetaVerdaderaFinal, etiquetaFalsaFinal);

        // --- Bloques de etiquetas finales (opcional, el flujo podría ser manejado por los saltos generados) ---
        // El código que depende del resultado final (verdadero o falso) iría después de la llamada
        // a procesarExpresion, usando las etiquetas retornadas para dirigir el flujo.
        // Por ejemplo, si la llamada fue para un IF:
        // procesarExpresion(condicion);
        // gen3d.gc("LABEL", null, null, etiquetaVerdaderaFinal); // Código si es verdadero
        // ... (cuerpo del if) ...
        // gen3d.gc("GOTO", null, null, etiquetaFin); // Saltar el else
        // gen3d.gc("LABEL", null, null, etiquetaFalsaFinal); // Código si es falso (o el else)
        // ... (cuerpo del else) ...
        // gen3d.gc("LABEL", null, null, etiquetaFin); // Punto final después del if/else
        // Mensaje de depuración (opcional)
        // gen3d.out.println("// ---- Fin de evaluación para: " + expresion + " ----\n");
        // Retornar las etiquetas generadas para que el llamador las use
        ArrayList<String> etiquetas = new ArrayList<>();
        etiquetas.add(etiquetaVerdaderaFinal);
        etiquetas.add(etiquetaFalsaFinal);
        etiquetas.add(etiquetaFin); // Incluirla si se usa consistentemente

        return etiquetas;
    }

    /**
     * Función auxiliar recursiva para generar código 3D para expresiones
     * booleanas. Implementa cortocircuito para 'oo' (OR) y 'yy' (AND). Salta a
     * etiquetaVerdadera si la subexpresión 'expr' es verdadera, de lo contrario
     * salta a etiquetaFalsa. **MODIFICADO:** El caso base ahora maneja
     * expresiones relacionales que pueden contener expresiones aritméticas en
     * sus operandos, generando código 3D para la aritmética antes de la
     * comparación relacional.
     *
     * @param expr La subexpresión actual que se está procesando.
     * @param etiquetaVerdadera La etiqueta de destino si 'expr' se evalúa como
     * verdadera.
     * @param etiquetaFalsa La etiqueta de destino si 'expr' se evalúa como
     * falsa.
     */
    private void procesarExpresionRecursivo(String expr, String etiquetaVerdadera, String etiquetaFalsa) {
        expr = expr.trim();
        //System.out.println("DEBUG: Procesando recursivo: '" + expr + "', V=" + etiquetaVerdadera + ", F=" + etiquetaFalsa); // Debug

        // 1. Manejar paréntesis envolventes para toda la expresión actual
        //    Asegurarse de que los paréntesis realmente envuelven todo en el nivel 0
        while (expr.startsWith("(") && expr.endsWith(")")) {
            int balance = 0;
            boolean envuelveTodaLaExpresion = true;
            // Verificar si el primer '(' coincide con el último ')' en el nivel 0
            for (int i = 0; i < expr.length() - 1; i++) { // Iterar hasta el penúltimo carácter
                if (expr.charAt(i) == '(') {
                    balance++;
                } else if (expr.charAt(i) == ')') {
                    balance--;
                }
                // Si el balance es cero antes de llegar al final, los paréntesis externos no envuelven todo
                if (balance == 0 && i < expr.length() - 2) {
                    envuelveTodaLaExpresion = false;
                    break;
                }
                // Si el balance se vuelve negativo, es una expresión inválida o par no coincidente
                if (balance < 0) {
                    // Este caso indica paréntesis mal formados, pero podríamos proceder asumiendo
                    // que el analizador sintáctico manejó esto. Para robustez, se podría agregar manejo de errores.
                    envuelveTodaLaExpresion = false; // Tratar como no envuelto
                    break;
                }
            }
            // Verificar el balance final después de considerar el último carácter
            if (envuelveTodaLaExpresion && expr.charAt(expr.length() - 1) == ')') {
                balance--;
            }

            if (envuelveTodaLaExpresion && balance == 0) {
                // Los paréntesis envuelven toda la expresión, quitarlos y recursar
                expr = expr.substring(1, expr.length() - 1).trim();
                //System.out.println("DEBUG: Paréntesis externos eliminados: '" + expr + "'"); // Debug
                // Continuar el bucle en caso de envolturas múltiples como ((expr))
            } else {
                // Los paréntesis no envuelven toda la expresión en el nivel 0, romper el bucle
                break;
            }
        }

        // 2. Encontrar el operador lógico principal ('oo' tiene menor precedencia que 'yy')
        //    Escanear la expresión, respetando el anidamiento de paréntesis.
        int nivelParen = 0;
        int indiceDivision = -1;
        String operadorLogico = null; // Será "oo" o "yy"

        // Encontrar el ÚLTIMO operador 'oo' en el nivel de paréntesis 0
        int ultimoIndiceOr = -1;
        nivelParen = 0; // Reiniciar nivel para la búsqueda
        for (int i = 0; i < expr.length() - 1; i++) { // Necesita length-1 porque el operador tiene 2 caracteres
            char c = expr.charAt(i);
            if (c == '(') {
                nivelParen++;
            } else if (c == ')') {
                nivelParen--;
            } else if (nivelParen == 0 && c == 'o' && expr.charAt(i + 1) == 'o') {
                // Aquí se podría añadir una comprobación más estricta de límites (espacios/paréntesis) si fuera necesario
                ultimoIndiceOr = i;
                // Continuar buscando el último
            }
        }

        if (ultimoIndiceOr != -1) {
            indiceDivision = ultimoIndiceOr;
            operadorLogico = "oo";
        } else {
            // No se encontró 'oo' en el nivel 0, buscar el ÚLTIMO 'yy' en el nivel 0
            nivelParen = 0; // Reiniciar para la búsqueda de 'yy'
            int ultimoIndiceAnd = -1;
            for (int i = 0; i < expr.length() - 1; i++) {
                char c = expr.charAt(i);
                if (c == '(') {
                    nivelParen++;
                } else if (c == ')') {
                    nivelParen--;
                } else if (nivelParen == 0 && c == 'y' && expr.charAt(i + 1) == 'y') {
                    ultimoIndiceAnd = i;
                    // Continuar buscando el último
                }
            }
            if (ultimoIndiceAnd != -1) {
                indiceDivision = ultimoIndiceAnd;
                operadorLogico = "yy";
            }
        }

        // 3. Generar código basado en el operador encontrado (o caso base)
        if (operadorLogico != null) {
            // Se encontró un operador lógico: dividir la expresión y recursar
            String exprIzquierda = expr.substring(0, indiceDivision).trim();
            String exprDerecha = expr.substring(indiceDivision + 2).trim(); // Saltar el operador de 2 caracteres

            // Mensaje de depuración (opcional)
            // gen3d.out.println("// Operador principal encontrado: '" + operadorLogico + "' en \"" + expr + "\"");
            if (operadorLogico.equals("oo")) {
                // OR con cortocircuito: L oo R
                // Si L es VERDADERO, toda la expresión es VERDADERA (goto etiquetaVerdadera).
                // Si L es FALSO, necesitamos evaluar R.
                String etiquetaIzquierdaFalsa = gen3d.nuevaEtiq(); // Etiqueta para cuando L es falso

                // gen3d.out.println("// -> Evaluando lado izquierdo de 'oo': " + exprIzquierda);
                procesarExpresionRecursivo(exprIzquierda, etiquetaVerdadera, etiquetaIzquierdaFalsa);

                // El código aquí se alcanza SÓLO si exprIzquierda fue FALSA.
                gen3d.gc("LABEL", null, null, etiquetaIzquierdaFalsa);
                // gen3d.out.println("// -> Lado izquierdo de 'oo' fue falso, evaluando lado derecho: " + exprDerecha);
                procesarExpresionRecursivo(exprDerecha, etiquetaVerdadera, etiquetaFalsa);

            } else { // operadorLogico debe ser "yy"
                // AND con cortocircuito: L yy R
                // Si L es FALSO, toda la expresión es FALSA (goto etiquetaFalsa).
                // Si L es VERDADERO, necesitamos evaluar R.
                String etiquetaIzquierdaVerdadera = gen3d.nuevaEtiq(); // Etiqueta para cuando L es verdadero

                // gen3d.out.println("// -> Evaluando lado izquierdo de 'yy': " + exprIzquierda);
                procesarExpresionRecursivo(exprIzquierda, etiquetaIzquierdaVerdadera, etiquetaFalsa);

                // El código aquí se alcanza SÓLO si exprIzquierda fue VERDADERA.
                gen3d.gc("LABEL", null, null, etiquetaIzquierdaVerdadera);
                // gen3d.out.println("// -> Lado izquierdo de 'yy' fue verdadero, evaluando lado derecho: " + exprDerecha);
                procesarExpresionRecursivo(exprDerecha, etiquetaVerdadera, etiquetaFalsa);
            }
        } else {
            // 4. Caso Base: No se encontró operador lógico 'oo' o 'yy' en el nivel 0.
            //    Asumir que 'expr' es una condición relacional simple (ej., "a < b", "flag == true", "x <= (y+1)*2").
            //    **NUEVO:** Analizar la expresión para encontrar el operador relacional y evaluar
            //    los operandos (que pueden ser aritméticos) antes de generar el IF.

            // gen3d.out.println("// Evaluando condicion base/relacional: " + expr); // Debug
            // 4.1 Buscar el operador relacional principal en el nivel 0 de paréntesis
            int indiceOpRel = -1;
            String opRel = null;
            int lenOpRel = 0;
            nivelParen = 0;
            String[] opsRelacionales = {"<=", ">=", "==", "!=", "<", ">"}; // Orden importa: de más largo a más corto

            for (int i = 0; i < expr.length(); i++) {
                char c = expr.charAt(i);
                if (c == '(') {
                    nivelParen++;
                } else if (c == ')') {
                    nivelParen--;
                } else if (nivelParen == 0) {
                    // Intentar encontrar un operador relacional en esta posición
                    for (String op : opsRelacionales) {
                        if (expr.startsWith(op, i)) {
                            opRel = op;
                            indiceOpRel = i;
                            lenOpRel = op.length();
                            //System.out.println("DEBUG: Encontrado opRel '" + opRel + "' en indice " + indiceOpRel); // Debug
                            break; // Encontrado el primer (y único esperado) operador relacional en nivel 0
                        }
                    }
                }
                if (opRel != null) {
                    break; // Salir del bucle principal si ya se encontró
                }
            }

            // 4.2 Si se encontró un operador relacional, procesar operandos
            if (opRel != null) {
                String opIzqStr = expr.substring(0, indiceOpRel).trim();
                String opDerStr = expr.substring(indiceOpRel + lenOpRel).trim();
                //System.out.println("DEBUG: OpIzq='" + opIzqStr + "', OpDer='" + opDerStr + "'"); // Debug

                String opIzqFinal = opIzqStr; // Valor por defecto si es simple
                String opDerFinal = opDerStr; // Valor por defecto si es simple

                // 4.3 Evaluar operando izquierdo si es aritmético
                if (contieneOperadoresAritmeticos(opIzqStr)) {
                    //System.out.println("DEBUG: OpIzq '" + opIzqStr + "' es aritmético."); // Debug
                    opIzqFinal = evaluarExpresionAritmetica3D(opIzqStr);
                    //System.out.println("DEBUG: OpIzq evaluado a temporal: " + opIzqFinal); // Debug
                }

                // 4.4 Evaluar operando derecho si es aritmético
                if (contieneOperadoresAritmeticos(opDerStr)) {
                    // System.out.println("DEBUG: OpDer '" + opDerStr + "' es aritmético."); // Debug
                    opDerFinal = evaluarExpresionAritmetica3D(opDerStr);
                    //System.out.println("DEBUG: OpDer evaluado a temporal: " + opDerFinal); // Debug
                }

                // 4.5 Generar el salto condicional con los operandos (posiblemente temporales)
                String condicionFinal = opIzqFinal + " " + opRel + " " + opDerFinal;
                //System.out.println("DEBUG: Generando IF: " + condicionFinal + " GOTO " + etiquetaVerdadera); // Debug
                gen3d.gc("IF", condicionFinal, null, etiquetaVerdadera); // Si la condición es verdadera, saltar a la etiqueta verdadera
                gen3d.gc("GOTO", null, null, etiquetaFalsa);             // De lo contrario, saltar a la etiqueta falsa

            } else {
                // 4.6 No se encontró operador relacional (podría ser una variable booleana simple o un literal true/false)
                //     o podría ser un error si se esperaba una expresión relacional.
                //     Por ahora, asumimos que es una condición simple como "variableBooleana" o "true".
                //     NOTA: El manejo de 'not' o negación necesitaría lógica adicional aquí o antes.
                //System.out.println("DEBUG: No se encontró OpRel, tratando como simple: " + expr); // Debug
                // Generar el salto condicional basado directamente en la expresión restante
                // Esto asume que la VM o el intérprete de 3AC puede manejar "IF variableBooleana GOTO L"
                // o "IF true GOTO L".
                gen3d.gc("IF", expr, null, etiquetaVerdadera);
                gen3d.gc("GOTO", null, null, etiquetaFalsa);
            }
        }
    }

    /**
     * Verifica si una cadena de expresión contiene operadores aritméticos o
     * paréntesis, indicando que necesita evaluación 3D.
     *
     * @param expr El operando a verificar.
     * @return true si contiene operadores aritméticos o paréntesis, false en
     * caso contrario.
     */
    private boolean contieneOperadoresAritmeticos(String expr) {
        // Busca la presencia de operadores aritméticos comunes o paréntesis
        return expr.contains("+") || expr.contains("-") || expr.contains("*")
                || expr.contains("/") || expr.contains("%") || expr.contains("(");
        // Nota: Podríamos querer ignorar el '-' unario inicial si fuera necesario,
        // pero para la mayoría de los casos, esto es suficiente.
    }

    /**
     * Evalúa una expresión aritmética dada (en notación infija), genera el
     * código de tres direcciones correspondiente, y devuelve el nombre de la
     * variable temporal que almacena el resultado final.
     *
     * @param expresionAritmetica La expresión aritmética infija como String
     * (ej., "(y+1)*2").
     * @return El nombre de la variable temporal (ej., "t3") que contiene el
     * resultado, o la expresión original si es un operando simple
     * (identificador o número).
     */
    private String evaluarExpresionAritmetica3D(String expresionAritmetica) {
        //System.out.println("DEBUG: Evaluando Aritmética: " + expresionAritmetica); // Debug
        ArrayList<String> tokensInfija = tokenizar(expresionAritmetica); // Usar el tokenizador existente

        // Si es solo un token, es un operando simple, devolverlo directamente
        if (tokensInfija.size() == 1 && !esOperador(tokensInfija.get(0))) {
            //System.out.println("DEBUG: Expresión aritmética es simple: " + tokensInfija.get(0)); // Debug
            return tokensInfija.get(0);
        }

        ArrayList<String> posfija = InfijaAPosfija(tokensInfija); // Usar la conversión existente
        //System.out.println("DEBUG: Posfija para " + expresionAritmetica + ": " + posfija); // Debug

        Stack<String> pilaOperandos = new Stack<>();
        String resultadoFinal = null; // Para almacenar el resultado de la última operación

        for (String simbolo : posfija) {
            if (!esOperador(simbolo)) { // Si es un operando (variable, número, temporal)
                pilaOperandos.push(simbolo);
                //System.out.println("DEBUG: PUSH operando: " + simbolo); // Debug
            } else { // Si es un operador
                if (pilaOperandos.size() < 2) {
                    System.err.println("Error de evaluación 3D: Faltan operandos para el operador '" + simbolo + "' en la expresión '" + expresionAritmetica + "'");
                    // Manejar el error apropiadamente, quizás retornar un valor de error o lanzar excepción
                    return "ERROR_EVAL";
                }
                String operando2 = pilaOperandos.pop();
                String operando1 = pilaOperandos.pop();
                //System.out.println("DEBUG: POP operandos: " + operando1 + ", " + operando2 + " para OP: " + simbolo); // Debug
                String tempVar = gen3d.nuevaTemp(); // Generar una nueva variable temporal para el resultado
                //System.out.println("DEBUG: Generando 3D: " + tempVar + " = " + operando1 + " " + simbolo + " " + operando2); // Debug
                gen3d.gc(simbolo, operando1, operando2, tempVar); // Generar código 3D para la operación
                pilaOperandos.push(tempVar); // Apilar la variable temporal resultante
                //System.out.println("DEBUG: PUSH resultado temporal: " + tempVar); // Debug
                resultadoFinal = tempVar; // Actualizar el último resultado conocido
            }
        }

        // Al final, la pila debe contener exactamente un resultado (la variable temporal final)
        if (pilaOperandos.size() == 1) {
            resultadoFinal = pilaOperandos.pop();
            //System.out.println("DEBUG: Resultado final de evaluación 3D: " + resultadoFinal); // Debug
            return resultadoFinal;
        } else if (pilaOperandos.isEmpty() && resultadoFinal != null) {
            //System.out.println("DEBUG: Pila vacía, usando último resultado: " + resultadoFinal); // Debug
            return resultadoFinal; // Puede suceder si la última operación ya dejó el resultado final
        } else {
            System.err.println("Error de evaluación 3D: La pila final no tiene un solo resultado para la expresión '" + expresionAritmetica + "'. Tamaño: " + pilaOperandos.size());
            // Manejar el error
            while (!pilaOperandos.isEmpty()) { // Vaciar pila para depurar
                System.err.println("  -> Remanente en pila: " + pilaOperandos.pop());
            }
            return "ERROR_EVAL_FINAL";
        }
    }

    public void posfija3D(ArrayList<String> posfija) {
        // Pila pila = new Pila();
        Stack<String> pila = new Stack<>();

        for (String simbolo : posfija) {
            if (!esOperador(simbolo)) //si simbolo es un operando se mete a la pila // notacion.esOperador()...
            {
                pila.push(simbolo);
            } else //sí simbolo es un operador, se sacan los dos operandos del tope de la pila
            {
                String operando2 = pila.pop();
                String operando1 = pila.pop();
                varTemp = gen3d.nuevaTemp();
                gen3d.gc(simbolo, operando1, operando2, varTemp);
                System.out.println(simbolo + " " + operando1 + " " + operando2 + " " + varTemp);
                //guardar las declaraciones de las variables operando1, operando2 y temp para el codigo en ensamblador
                pila.push(varTemp);
            }
        }
        String operando1 = pila.pop();
        String operacion = pila.pop();
        String resultado = pila.pop();
        gen3d.gc(operacion, operando1, "", resultado);
        System.out.println(operacion + " " + operando1 + " " + resultado);
        //guardar las declaraciones de las variables operando1 y resultado para el código en ensamblador
    }

    public int posSigToken(Production tokens, int posicionActual, String tokenReferencia) {
        if (posicionActual >= (tokens.getSizeTokens() - 1)) {
            System.out.println("Token no encontrado: " + tokenReferencia);
            return -1;
        }
        while (!tokens.lexicalCompRank(posicionActual).equals(tokenReferencia)) {
            if (posicionActual >= (tokens.getSizeTokens() - 1)) {
                System.out.println("Token no encontrado: " + tokenReferencia);
                return -1;
            }
            posicionActual++;
        }
        return (posicionActual + 1);
    }

    /**
     * Encuentra el índice de la *siguiente* llave de cierre '}' encontrada a
     * partir de (e incluyendo) el `indiceInicio` dado, respetando el
     * anidamiento de llaves encontrado durante la búsqueda.
     *
     * Si encuentra una '{' incrementa un contador de nivel. Si encuentra una
     * '}' y el contador es > 0, decrementa el contador (es una llave anidada).
     * Si encuentra una '}' y el contador es 0, esa es la llave buscada.
     *
     * @param indiceInicio El índice desde el cual comenzar la búsqueda
     * (inclusive).
     * @param tokens El objeto que contiene la lista/secuencia de tokens.
     * @return El índice del primer token '}' encontrado que no está balanceando
     * una '{' encontrada después de `indiceInicio`, o -1 si no se encuentra
     * ninguna '}' adecuada antes del final de los tokens o si el índice de
     * inicio es inválido.
     */
    public int posSigLlave(Production tokens, int indiceInicio) {

        // 1. Validación de la entrada básica
        if (tokens == null || indiceInicio < 0) {
            System.err.println("Error [encontrarSiguienteLlaveCierre]: Índice de inicio (" + indiceInicio + ") inválido.");
            return -1; // Índice inválido
        }
        // Permitimos que indiceInicio sea >= getSizeTokens(), el bucle no se ejecutará.

        // 2. Lógica de búsqueda con contador de anidamiento
        int nivelAnidamiento = 0; // Nivel de anidamiento RELATIVO al inicio de la búsqueda
        int indiceActual = indiceInicio;

        while (indiceActual < tokens.getSizeTokens()) {
            String lexemaActual = tokens.lexemeRank(indiceActual);

            if (lexemaActual.equals("{")) {
                // Encontramos una llave de apertura durante la búsqueda, aumentamos el nivel de anidamiento
                nivelAnidamiento++;
            } else if (lexemaActual.equals("}")) {
                // Encontramos una llave de cierre
                if (nivelAnidamiento > 0) {
                    // Esta llave cierra un nivel abierto DESPUÉS de indiceInicio.
                    // La ignoramos para el propósito de encontrar la *siguiente* llave
                    // de cierre de un nivel externo o del nivel donde empezamos.
                    nivelAnidamiento--;
                } else {
                    // nivelAnidamiento es 0. Esto significa que esta llave de cierre
                    // no está balanceando una llave de apertura encontrada *durante esta búsqueda*
                    // (es decir, desde indiceInicio). Esta es la "siguiente" llave
                    // de cierre que buscamos.
                    return indiceActual; // ¡Encontrada!
                }
            }
            // Ignorar cualquier otro tipo de token

            indiceActual++; // Mover al siguiente token
        }

        // 3. Manejo de caso: No encontrada
        // Si el bucle termina, no se encontró ninguna llave de cierre adecuada.
        // System.err.println("Info [encontrarSiguienteLlaveCierre]: No se encontró ninguna llave de cierre '}' a partir del índice " + indiceInicio); // Esto puede ser normal
        return -1; // No se encontró
    }

    public int Ejecutar() {
        if (numberOfTabs == 0) {
            return 0;
        }

        int compilationExitCode = compilar();
        if (compilationExitCode != 0) {
            return compilationExitCode;
        }

        // Ejecución...
        resultadosdeCompilacion.append("\n\nEjecutando...");
        resultadosdeCompilacion.append("\nEl programa ha terminado. Exit code: 0\n");
        resultadosdeCompilacion.append("***** Fin de la ejecución *****\n");
        return 0;
    }

    // Método para separar el código por renglones y palabras en un array 2D
    public static String[][] splitText(String text) {
        // Separar el texto por renglones
        String[] lines = text.split("\n");

        // Crear el array 2D 
        String[][] wordsByLine = new String[lines.length][];

        // Separar cada renglón por palabras y guardarlas en el array
        for (int i = 0; i < lines.length; i++) {
            wordsByLine[i] = lines[i].split("\\s+"); // Regex de whitespaces
        }

        return wordsByLine;
    }

    public void abrirArchivo() {
        JFileChooser fileChooser = new JFileChooser();

        // Filtro .mp
        FileNameExtensionFilter filter = new FileNameExtensionFilter("Archivos MP (*.mp)", "mp");
        fileChooser.setFileFilter(filter);

        // Cargar preferencias de ruta de trabajo
        String lastUsedFolder = props.getProperty("RutaTrabajo", System.getProperty("user.home") + File.separator + "OneDrive" + File.separator + "Documents");
        if (lastUsedFolder == null) {
            lastUsedFolder = System.getProperty("user.home") + File.separator + "OneDrive" + File.separator + "Documents";
        }
        fileChooser.setCurrentDirectory(new File(lastUsedFolder));

        // Abrir ventana para elegir el archivo
        int result = fileChooser.showOpenDialog(null);

        // Si no se eligió ninguno, regresarse
        if (result != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File selectedFile = fileChooser.getSelectedFile();
        String path = selectedFile.getAbsolutePath();

        // Agregar nueva pestaña si es necesario
        if (numberOfTabs == 0 || filepaths[jTabbedPane1.getSelectedIndex()] != null || !textAreas1[jTabbedPane1.getSelectedIndex()].getText().equals("")) {
            crearNuevaPestana();
        }

        // Cargar contenido y actualizar variables
        try {
            String fileContent = Files.readString(Paths.get(path));
            textAreas1[jTabbedPane1.getSelectedIndex()].setText(fileContent);
            guardarRuta(path, jTabbedPane1.getSelectedIndex());
            modificado[jTabbedPane1.getSelectedIndex()] = false;
        } catch (IOException ex) {
            Logger.getLogger(main.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public static String InfijaAPrefija(String expresion) {
        ArrayList<String> tokens = tokenizar(expresion);
        Stack<String> pila = new Stack<>();
        String prefija = "";

        for (int i = tokens.size() - 1; i >= 0; i--) {
            String token = tokens.get(i);
            if (token.equals(")")) {
                pila.push(token);
            } else if (token.equals("(")) {
                while (!pila.isEmpty() && !pila.peek().equals(")")) {
                    prefija = pila.pop() + " " + prefija;
                }
                pila.pop();
            } else if (esOperador(token)) {
                while (!pila.isEmpty() && esOperador(pila.peek())) {
                    String topOp = pila.peek();
                    // Condición integrada para manejar asociatividad
                    boolean debeDesapilar
                            = ((token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/"))
                            && precedencia(topOp) > precedencia(token))
                            || (token.equals("^")
                            && precedencia(topOp) >= precedencia(token));

                    if (debeDesapilar) {
                        prefija = pila.pop() + " " + prefija;
                    } else {
                        break;
                    }
                }
                pila.push(token);
            } else {
                prefija = token + " " + prefija;
            }
        }

        while (!pila.isEmpty()) {
            prefija = pila.pop() + " " + prefija;
        }

        return prefija.trim();
    }

    public static ArrayList<String> InfijaAPosfija(ArrayList<String> tokens) {
        // 1. Convertir la expresión en una lista de tokens (soporta variables de varios caracteres)
        //ArrayList<String> tokens = tokenizar(expresion);

        // 2. Pila para operadores
        Stack<String> pila = new Stack<>();

        // 3. String para ir formando la expresión posfija
        // String posfija = "";
        // Lista para la expresión posfija
        ArrayList<String> posfija = new ArrayList<>();

        // 4. Recorrer la lista de tokens de izquierda a derecha
        for (String token : tokens) {

            // Si el token es un operando (variable, número, etc.), se agrega a la salida
            if (!esOperador(token) && !token.equals("(") && !token.equals(")")) {
                posfija.add(token);
            } // Si es un paréntesis de apertura, se apila
            else if (token.equals("(")) {
                pila.push(token);
            } // Si es un paréntesis de cierre
            else if (token.equals(")")) {
                // Desapilar hasta encontrar '('
                while (!pila.isEmpty() && !pila.peek().equals("(")) {
                    posfija.add(pila.pop());
                }
                // Sacar el '(' de la pila (pero no agregarlo a la salida)
                if (!pila.isEmpty() && pila.peek().equals("(")) {
                    pila.pop();
                }
            } // Si es operador
            else if (esOperador(token)) {
                /*
                 * Desapilar mientras:
                 *   1) La pila no esté vacía
                 *   2) El tope de la pila sea un operador
                 *   3) La precedencia del tope sea >= que la del operador actual
                 *      (salvo el caso de ^, que es asociativo por la derecha)
                 */
                while (!pila.isEmpty() && esOperador(pila.peek())
                        && precedencia(pila.peek()) >= precedencia(token)) {

                    // Caso especial de la potencia ^ (asociativa por la derecha):
                    // Si el operador actual es ^ y el de la pila también es ^, no desapilar.
                    if (token.equals("^") && pila.peek().equals("^")) {
                        break;
                    }
                    posfija.add(pila.pop());
                }
                // Apilar el operador actual
                pila.push(token);
            }
        }

        // 5. Si quedan operadores en la pila, desapilarlos
        while (!pila.isEmpty()) {
            posfija.add(pila.pop());
        }

        // Se retorna la cadena posfija, quitando espacios extra al final
        return posfija;
    }

    public static double EvaluarPosfija(String expresion) {
        // 1. Separar la cadena en tokens (asumiendo que están separados por espacios)
        String[] tokens = expresion.trim().split("\\s+");

        // 2. Pila para los valores numéricos
        Stack<Double> pila = new Stack<>();

        // 3. Mapa para almacenar valores de variables (evita preguntar más de una vez)
        Map<String, Double> valoresVariables = new HashMap<>();

        // 4. Recorrer los tokens de izquierda a derecha
        for (String token : tokens) {
            if (esOperador(token)) {
                // Es un operador: intentar desapilar el operando derecho
                if (pila.isEmpty()) {
                    throw new IllegalArgumentException(
                            "Expresión posfija inválida: falta operando para el operador " + token
                    );
                }
                double b = pila.pop(); // operando derecho

                // Revisar si hay operando izquierdo o no
                if (pila.isEmpty()) {
                    // No hay operando izquierdo => podría ser operador unario (+ o -)
                    double resultado;
                    switch (token) {
                        case "-":
                            // Operador unario: cambiar el signo
                            resultado = -b;
                            break;
                        case "+":
                            // Operador unario: no cambiar el signo
                            resultado = b;
                            break;
                        default:
                            // * / ^ requieren dos operandos
                            throw new IllegalArgumentException(
                                    "Operador \"" + token + "\" requiere dos operandos y no se encontró el operando izquierdo."
                            );
                    }
                    pila.push(resultado);
                } else {
                    // Hay operando izquierdo
                    double a = pila.pop();
                    double resultado;
                    switch (token) {
                        case "+":
                            resultado = a + b;
                            break;
                        case "-":
                            resultado = a - b;
                            break;
                        case "*":
                            resultado = a * b;
                            break;
                        case "/":
                            resultado = a / b;
                            break;
                        case "^":
                            resultado = Math.pow(a, b);
                            break;
                        default:
                            throw new IllegalArgumentException("Operador no soportado: " + token);
                    }
                    pila.push(resultado);
                }

            } else {
                // No es operador: intentar convertirlo a número o tratarlo como variable
                try {
                    double valorNumerico = Double.parseDouble(token);
                    pila.push(valorNumerico);
                } catch (NumberFormatException e) {
                    // Es una variable
                    if (!valoresVariables.containsKey(token)) {
                        // Pedir valor al usuario hasta que sea válido
                        double valorVar = solicitarValorVariable(token);
                        // Guardarlo en el mapa para no preguntar otra vez
                        valoresVariables.put(token, valorVar);
                    }
                    // Apilar el valor de la variable
                    pila.push(valoresVariables.get(token));
                }
            }
        }

        // 5. Al final, en la pila debe quedar un único valor: el resultado
        if (pila.size() != 1) {
            throw new IllegalArgumentException(
                    "Expresión posfija inválida: sobran o faltan operandos (elementos en la pila: " + pila.size() + ")."
            );
        }

        return pila.pop();
    }

    private static double solicitarValorVariable(String nombreVariable) {
        while (true) {
            String input = JOptionPane.showInputDialog(
                    "Introduce el valor para la variable \"" + nombreVariable + "\" (double):"
            );
            if (input == null) {
                // Si el usuario cancela o cierra el diálogo, lanzamos una excepción
                throw new RuntimeException("La entrada de la variable \"" + nombreVariable + "\" fue cancelada.");
            }
            try {
                // Intentar convertir a double
                return Double.parseDouble(input);
            } catch (NumberFormatException ex) {
                // Mostrar mensaje de error y volver a preguntar
                JOptionPane.showMessageDialog(null,
                        "Valor no válido. Por favor, introduce un número válido para \"" + nombreVariable + "\".",
                        "Error de entrada",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    private static ArrayList<String> tokenizar(String expresion) {
        ArrayList<String> tokens = new ArrayList<>();
        int i = 0;
        while (i < expresion.length()) {
            char c = expresion.charAt(i);

            // Ignorar espacios en blanco
            if (Character.isWhitespace(c)) {
                i++;
                continue;
            }

            // Si es letra o dígito, seguir leyendo para formar un token completo
            if (Character.isLetterOrDigit(c)) {
                StringBuilder sb = new StringBuilder();
                sb.append(c);
                i++;
                // Continuar mientras sea letra o dígito
                while (i < expresion.length() && Character.isLetterOrDigit(expresion.charAt(i))) {
                    sb.append(expresion.charAt(i));
                    i++;
                }
                tokens.add(sb.toString());
            } // Caso contrario, es un operador o un paréntesis (token de un solo carácter)
            else {
                tokens.add(String.valueOf(c));
                i++;
            }
        }
        return tokens;
    }

    private static boolean esOperador(String token) {
        return token.equals("+") || token.equals("-")
                || token.equals("*") || token.equals("/")
                || token.equals("^");
    }

    private static int precedencia(String op) {
        switch (op) {
            case "+":
            case "-":
                return 1;
            case "*":
            case "/":
                return 2;
            case "^":
                return 3; // Mayor precedencia
            default:
                return -1;
        }
    }

    public void crearNuevaPestana() {
        // Crear los componentes que lleva la nueva pestaña
        panes[numberOfTabs] = new JPanel();
        scrollPanes1[numberOfTabs] = new JScrollPane();
        textAreas1[numberOfTabs] = new JTextArea();
//        tln[numberOfTabs] = new TextLineNumber(textAreas1[numberOfTabs]);

        // Establecer que no ha sido modificado
        modificado[numberOfTabs] = false;

        // Establecer propiedades del nuevo textarea
        textAreas1[numberOfTabs].setColumns(20);
        textAreas1[numberOfTabs].setRows(5);

        // Establecer la fuente de los textareas1
        String font = props.getProperty("Fuente", "Arial");
        String style = props.getProperty("Estilo", String.valueOf(Font.PLAIN));
        String size = props.getProperty("Tamano", "12");
        textAreas1[numberOfTabs].setFont(new Font(font, Integer.parseInt(style), Integer.parseInt(size)));

        // Evento para mostrar el popup menu en el nuevo textarea
        textAreas1[numberOfTabs].addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                if (evt.isPopupTrigger()) {
                    popupMenu.show(evt.getComponent(), evt.getX(), evt.getY());
                }
            }
        });

        // Evento para mostrar el renglón y columna actual del cursor
        textAreas1[numberOfTabs].addCaretListener(new CaretListener() {
            @Override
            public void caretUpdate(CaretEvent e) {
                try {
                    int caretpos = textAreas1[jTabbedPane1.getSelectedIndex()].getCaretPosition();
                    int row = textAreas1[jTabbedPane1.getSelectedIndex()].getLineOfOffset(caretpos);

                    int column = caretpos - textAreas1[jTabbedPane1.getSelectedIndex()].getLineStartOffset(row);
                    jLabel1.setText(bundle.getString("row") + ": " + (row + 1) + "   |   " + bundle.getString("column") + ": " + (column + 1));
                } catch (BadLocationException ex) {
                    Logger.getLogger(main.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        });

        // Agregar el DocumentListener al JTextArea (eventos para los números de línea y el asterisco *)
        textAreas1[numberOfTabs].getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                // Se llama cuando se inserta texto
                actualizarAsterisco();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                // Se llama cuando se elimina texto
                actualizarAsterisco();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                // Se llama cuando se cambia el estilo del texto (poco común en JTextArea)
                // onContentChanged();
            }
        });

        // Vincular el scrollpane1 con el textarea1
        scrollPanes1[numberOfTabs].setViewportView(textAreas1[numberOfTabs]);
        tln[numberOfTabs] = new TextLineNumber(textAreas1[numberOfTabs]);
        tln[numberOfTabs].setMinimumDisplayDigits(1);
        scrollPanes1[numberOfTabs].setRowHeaderView(tln[numberOfTabs]);

        // Establecer propiedades del jpanel nuevo
        javax.swing.GroupLayout jPanelLayout = new javax.swing.GroupLayout(panes[numberOfTabs]);
        panes[numberOfTabs].setLayout(jPanelLayout);

        jPanelLayout.setHorizontalGroup(
                jPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        //                        .addGroup(jPanelLayout.createSequentialGroup()
                        //.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(scrollPanes1[numberOfTabs], javax.swing.GroupLayout.DEFAULT_SIZE, 445, Short.MAX_VALUE)
        );

        jPanelLayout.setVerticalGroup(
                jPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(scrollPanes1[numberOfTabs], javax.swing.GroupLayout.DEFAULT_SIZE, 224, Short.MAX_VALUE)
        );

        // Otras cosas
        jTabbedPane1.addTab("newfile_" + numberOfTabs + ".mp", panes[numberOfTabs]); // Agregar la nueva pestaña ya configurada
        jTabbedPane1.setSelectedIndex(numberOfTabs); // Seleccionar la nueva pestaña
        numberOfTabs++; // Aumentar el contador de pestañas
    }

    private void actualizarAsterisco() {
        if (filepaths[jTabbedPane1.getSelectedIndex()] != null) { // Si tiene ruta
            // Poner el * en la pestaña (se ha modificado y no ha sido guardado)
            File file = new File(filepaths[jTabbedPane1.getSelectedIndex()]);
            String filename = file.getName();
            jTabbedPane1.setTitleAt(jTabbedPane1.getSelectedIndex(), filename + "*");
            modificado[jTabbedPane1.getSelectedIndex()] = true;
        } else { // Si no tiene ruta
            if (!modificado[jTabbedPane1.getSelectedIndex()]) {
                String title = jTabbedPane1.getTitleAt(jTabbedPane1.getSelectedIndex());
                jTabbedPane1.setTitleAt(jTabbedPane1.getSelectedIndex(), title + "*");
                modificado[jTabbedPane1.getSelectedIndex()] = true;
            }
        }

        int lineCount = textAreas1[jTabbedPane1.getSelectedIndex()].getDocument().getDefaultRootElement().getElementCount();
        StringBuilder lineNumbers = new StringBuilder();
        for (int i = 1; i <= lineCount; i++) {
            lineNumbers.append(i).append("\n");
        }
    }

    // Método para Ctrl + G (revisa si ya está guardado en una ruta o se tiene que preguntar por la ruta)
    public int guardarDialogo(int index) {
        if (numberOfTabs == 0) {
            return 0;
        }

        if (filepaths[index] != null) { // Si ya tiene una ruta, guardarlo ahí
            guardarArchivo(index);
            return 1;
        } else { // Si no, preguntar por la ruta y guardarlo
            JFileChooser fileChooser = new JFileChooser();

            // Filtro .mp
            FileNameExtensionFilter filter = new FileNameExtensionFilter("Archivos MP (*.mp)", "mp");
            fileChooser.setFileFilter(filter);

            // Cargar preferencias de ruta por defecto
            String lastUsedFolder = props.getProperty("RutaTrabajo", System.getProperty("user.home") + File.separator + "OneDrive" + File.separator + "Documents");
            if (lastUsedFolder == null) {
                lastUsedFolder = System.getProperty("user.home") + File.separator + "OneDrive" + File.separator + "Documents";
            }
            fileChooser.setCurrentDirectory(new File(lastUsedFolder));

            // Poner el nombre del archivo en el cuadro de diálogo
            String defaultFileName = jTabbedPane1.getTitleAt(index);

            // Si tiene el *, quitárselo
            if (defaultFileName.endsWith("*")) {
                defaultFileName = defaultFileName.substring(0, defaultFileName.length() - 1);
            }
            fileChooser.setSelectedFile(new File(defaultFileName));

            fileChooser.setDialogTitle("Guardar archivo: " + defaultFileName);
            int result = fileChooser.showSaveDialog(null);

            if (result == JFileChooser.APPROVE_OPTION) {
                File selectedFile = fileChooser.getSelectedFile();
                String filePath = selectedFile.getAbsolutePath();
                // prefs.put(LAST_USED_FOLDER_KEY, selectedFile.getParent());

                if (!filePath.endsWith(".mp")) {
                    filePath = filePath + ".mp";
                }
                guardarRuta(filePath, index);
                guardarArchivo(index);
                JOptionPane.showMessageDialog(null, "Archivo guradado en " + filepaths[index], "Guardado con éxito", JOptionPane.INFORMATION_MESSAGE);
                return 1;
            } else {
                return 0;
                // JOptionPane.showMessageDialog(null, "¡Ninguna ruta seleccionada!", "Advertencia", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    // Método para guardar un archivo (ya teniendo la ruta)
    public void guardarArchivo(int index) {
        if (filepaths[index] != null) {
            String text = textAreas1[index].getText(); // Obtener el contenido del textarea
            try (FileWriter fileWriter = new FileWriter(filepaths[index])) { // Abrir la ruta del archivo
                fileWriter.write(text); // Guardar el contenido en la ruta

                File file = new File(filepaths[index]);
                String filename = file.getName();
                jTabbedPane1.setTitleAt(index, filename);
                modificado[index] = false;
            } catch (IOException ex) {
                Logger.getLogger(main.class.getName()).log(Level.SEVERE, null, ex);
            }
        } else {

        }
    }

    public void guardarRuta(String path, int index) {
        filepaths[index] = path;
        File file = new File(path);
        String filename = file.getName();
        jTabbedPane1.setTitleAt(index, filename);
    }

    private int getArchivosSinGuardar() {
        int archivosSinGuardar = 0;
        for (int i = 0; i < numberOfTabs; i++) {
            if (modificado[i]) {
                archivosSinGuardar += 1;
            }
        }
        return archivosSinGuardar;
    }

    public void saveTabsState() {
        try (FileOutputStream fos = new FileOutputStream("tempTabsState.ser"); ObjectOutputStream oos = new ObjectOutputStream(fos)) {

            // Create a list of tab data
            ArrayList<TabData> tabDataList = new ArrayList<>();

            for (int i = 0; i < numberOfTabs; i++) {
                String title = jTabbedPane1.getTitleAt(i);
                String content = textAreas1[i].getText();
                boolean modified = modificado[i];
                String filepath = filepaths[i];

                // Store the data for each tab
                tabDataList.add(new TabData(title, content, modified, filepath));
            }

            // Serialize the list
            oos.writeObject(tabDataList);

        } catch (IOException ex) {
            Logger.getLogger(main.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void restoreTabsState() {
        File tempFile = new File("tempTabsState.ser");
        if (tempFile.exists()) {
            try (FileInputStream fis = new FileInputStream(tempFile); ObjectInputStream ois = new ObjectInputStream(fis)) {

                // Deserialize the tab data
                @SuppressWarnings("unchecked")
                ArrayList<TabData> tabDataList = (ArrayList<TabData>) ois.readObject();  // Cast to ArrayList

                for (TabData tabData : tabDataList) {
                    String tabTitle = tabData.title;

                    // Quitar el *, si lo tiene
//                    if (tabTitle.endsWith("*")) {
//                        tabTitle = tabTitle.substring(0, tabTitle.length() - 1);
//                    }
                    // Recreate each tab
                    crearNuevaPestana();  // Call your method to create a new tab
                    int index = numberOfTabs - 1; // The new tab will be the last one

                    textAreas1[index].setText(tabData.content);
                    modificado[index] = tabData.modified;
                    filepaths[index] = tabData.filepath;
                    jTabbedPane1.setTitleAt(index, tabTitle);
                }

            } catch (IOException | ClassNotFoundException ex) {
                Logger.getLogger(main.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

    public void actualizarFuente(Font f) {
        // Guardar propiedades en la variable
        props.setProperty("Fuente", f.getFamily());
        props.setProperty("Estilo", String.valueOf(f.getStyle()));
        props.setProperty("Tamano", String.valueOf(f.getSize()));

        // Actualizar las fuentes en los textareas
        for (int i = 0; i < numberOfTabs; i++) {
            textAreas1[i].setFont(f);
            tln[i].setFont(f);
            tln[i].setBorderGap((int) (f.getSize() * 0.5));
        }
    }

    // Guarda las propiedades a config.properties
    public void guardarConfiguracion() {
        try (FileOutputStream fos = new FileOutputStream("config.properties")) {
            props.store(fos, "Application Configuration");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void confirmacionSalir() {
        saveTabsState();
        props.setProperty("tabIndex", String.valueOf(jTabbedPane1.getSelectedIndex()));
        try (FileOutputStream fos = new FileOutputStream("config.properties")) {
            props.store(fos, "Application Configuration");
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.exit(0);

        /*if (archivosSinGuardar() != 0) {
            String[] options = {"Guardar todo", "No Guardar", "Cancelar"};
            int opcion = JOptionPane.showOptionDialog(
                    null, // Componente padre (null para centrar)
                    "Existen " + archivosSinGuardar() + " archivo(s) sin guardar, ¿desea guardarlos?", // Mensaje
                    "Confirmación", // Título del diálogo
                    JOptionPane.YES_NO_CANCEL_OPTION, // Tipo de opción
                    JOptionPane.QUESTION_MESSAGE, // Tipo de mensaje
                    null, // Icono (null para usar el predeterminado)
                    options, // Opciones personalizadas
                    options[0] // Opción predeterminada
            );
            if (opcion == JOptionPane.YES_OPTION) { // Guardar los archivos y salir
                // Guardar los que ya tiene ruta primero
                for (int i = 0; i < numberOfTabs; i++) {
                    if (modificado[i] && filepaths[i] != null) {
                        guardar(i);
                    }
                }
                // Guardar los que no tienen ruta (preguntarla)
                for (int i = 0; i < numberOfTabs; i++) {
                    if (modificado[i]) {
                        if (guardar(i) == 0) {
                            break;
                        }
                    }
                }
                // Si ya no queda ningún archivo por guardar, salir
                if (archivosSinGuardar() == 0) {
                    System.exit(0);
                }
            } else if (opcion == JOptionPane.NO_OPTION) {
                System.exit(0);
            }
        } else {
            int opcion = JOptionPane.showConfirmDialog(this,
                    "¿Estás seguro que deseas salir?", "Confirmación",
                    JOptionPane.YES_NO_OPTION);

            if (opcion == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        }*/
    }

    /**
     * Muestra la tabla de símbolos/variables obtenida del generador de
     * ensamblador en la JTable 'tabladeTokens'.
     *
     * @param generador La instancia de EnsambladorX86_DOS que contiene los
     * datos.
     */
    private void mostrarTablaSimbolos(EnsambladorX86 generador) {
        // Verificar si la JTable está disponible (podría ser null si no está en una GUI)
        if (tabladeSimbolos == null) {
            System.err.println("Error: La JTable 'tabladeSimbolos' no ha sido inicializada.");
            return;
        }

        // Verificar si el generador está disponible
        if (generador == null) {
            System.err.println("Error: La instancia del generador de ensamblador es nula.");
            // Limpiar la tabla si el generador no está disponible pero la tabla sí
            DefaultTableModel model = (DefaultTableModel) tabladeSimbolos.getModel();
            if (model != null) {
                model.setRowCount(0); // Limpiar datos existentes
            }
            return;
        }

        // --- Obtener el Modelo de la Tabla ---
        DefaultTableModel model;
        try {
            model = (DefaultTableModel) tabladeSimbolos.getModel();
        } catch (ClassCastException e) {
            System.err.println("Error: El modelo para 'tabladeSimbolos' no es un DefaultTableModel.");
            System.err.println("Asegúrate de que la tabla esté inicializada con un DefaultTableModel.");
            // Podrías forzar un nuevo DefaultTableModel aquí si las columnas son fijas,
            // pero es mejor asegurarse de que esté configurado correctamente de antemano.
            // Ejemplo:
            // String[] columnNames = {"Identificador", "Tipo de Dato", "Valor"};
            // model = new DefaultTableModel(columnNames, 0);
            // tabladeSimbolos.setModel(model);
            return; // Salir si el modelo es incorrecto
        }

        // --- Limpiar Datos Existentes ---
        // Establecer el conteo de filas a 0 para eliminar todas las filas existentes de manera eficiente
        model.setRowCount(0);

        // --- Obtener Datos del Generador ---
        ArrayList<EnsambladorX86.VariableInfo> listaVariables = generador.getTablaDeVariablesUtilizadas();

        // --- Poblar con Nuevos Datos ---
        if (listaVariables == null || listaVariables.isEmpty()) {
            System.out.println("La tabla de variables devuelta por el generador está vacía. Tabla limpiada.");
            return; // Nada más que hacer si la lista está vacía
        }

        // Iterar a través de la lista de VariableInfo
        for (EnsambladorX86.VariableInfo varInfo : listaVariables) {
            if (varInfo != null) { // Comprobar si el objeto VariableInfo es válido
                // Extraer los datos requeridos de VariableInfo
                String identificador = varInfo.nombre;  // Campo 'nombre' de VariableInfo
                String tipoDato = varInfo.tipo;     // Campo 'tipo' de VariableInfo
                String valor = varInfo.valor;       // Campo 'valor' de VariableInfo

                // Crear un array de Objects representando los datos de la fila
                Object[] rowData = {identificador, tipoDato, valor};

                // Añadir los datos de la fila al modelo de la tabla
                model.addRow(rowData);
            } else {
                System.err.println("Advertencia: Se encontró un objeto VariableInfo nulo en la lista.");
            }
        }
        System.out.println("Tabla de tokens/símbolos actualizada con " + listaVariables.size() + " entradas.");
    }

    private class claseSalir extends WindowAdapter {

        @Override
        public void windowClosing(WindowEvent e) {
            confirmacionSalir();
        }
    }

    public static void main(String args[]) {
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(main.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
//        try {
//            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
//        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
//            java.util.logging.Logger.getLogger(main.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        }
        //</editor-fold>
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                mainFrame = new main();
                mainFrame.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtonAbrir;
    private javax.swing.JButton jButtonAbrir3D;
    private javax.swing.JButton jButtonAbrir3D1;
    private javax.swing.JButton jButtonAbrir3D2;
    private javax.swing.JButton jButtonCerrarPestaña;
    private javax.swing.JButton jButtonCompilar;
    private javax.swing.JButton jButtonCopiar;
    private javax.swing.JButton jButtonCortar;
    private javax.swing.JButton jButtonEjecutar;
    private javax.swing.JButton jButtonGuardar;
    private javax.swing.JButton jButtonNuevo;
    private javax.swing.JButton jButtonPegar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JMenu jMenuAcercaDe;
    private javax.swing.JMenu jMenuArchivo;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenu jMenuCompilar;
    private javax.swing.JMenu jMenuEditar;
    private javax.swing.JMenu jMenuHerramientas;
    private javax.swing.JMenuItem jMenuItemAbrir;
    private javax.swing.JMenuItem jMenuItemCerrarProyecto;
    private javax.swing.JMenuItem jMenuItemCompilar;
    private javax.swing.JMenuItem jMenuItemConfiguracion;
    private javax.swing.JMenuItem jMenuItemCopiar;
    private javax.swing.JMenuItem jMenuItemCortar;
    private javax.swing.JMenuItem jMenuItemEjecutar;
    private javax.swing.JMenuItem jMenuItemGuardar;
    private javax.swing.JMenuItem jMenuItemNuevo;
    private javax.swing.JMenuItem jMenuItemPegar;
    private javax.swing.JMenuItem jMenuItemSalir;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTabbedPane jTabbedPane2;
    private javax.swing.JTabbedPane jTabbedPane3;
    private javax.swing.JTabbedPane jTabbedPane4;
    private javax.swing.JToolBar jToolBar1;
    private javax.swing.JTextArea resultadosdeCompilacion;
    private javax.swing.JTable tabladeSimbolos;
    private javax.swing.JTable tabladeTokens;
    // End of variables declaration//GEN-END:variables
}
