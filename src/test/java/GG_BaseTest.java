package test.java;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.Markup;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import org.openqa.selenium.UnexpectedAlertBehaviour;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.remote.CapabilityType;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.lang.reflect.Method;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

import main.java.utils.CC_Parametros;
import test.java.carritocompras.CC_Test;

public class GG_BaseTest {

    public static WebDriver driver;
    public ExtentHtmlReporter htmlReporter;
    public static ExtentReports extent;
    public static ExtentTest logger;

    @BeforeTest
    public void beforeTestMethod() {
        //Se inicializa el reporte
    	
    	//Obtener Fecha y Hora para reporte.
	    LocalTime hhora = LocalTime.now();
	    DateTimeFormatter f_t = DateTimeFormatter.ofPattern("HHmmss");
	    
	    LocalDate ffecha = LocalDate.now();
	    DateTimeFormatter f_d = DateTimeFormatter.ofPattern("yyyyMMdd");
		
	    String xHora = hhora.format(f_t).toString();
	    String xFecha = ffecha.format(f_d).toString();       
        
        String xSufijo = xFecha + "_" + xHora;
        //Fin
        
        htmlReporter = new ExtentHtmlReporter(CC_Parametros.gloDir + File.separator + 
        		       "reporte" + File.separator + "ReporteAutomatizacion_" + xSufijo + ".html");
        htmlReporter.config().setEncoding("utf-8");
        htmlReporter.config().setDocumentTitle("Reporte Automatizaci�n");
        htmlReporter.config().setReportName("Resultado Pruebas Automatizadas");
        htmlReporter.config().setTheme(Theme.DARK);
        
        extent = new ExtentReports();
        extent.attachReporter(htmlReporter);
        extent.setSystemInfo("Tester Automatizador", CC_Parametros.nombreAutomatizador);
        extent.setSystemInfo("Projecto", CC_Parametros.nombreProyecto);
    }

    @BeforeMethod
    @Parameters(value = {"browserName"})
    public void beforeMethodMethod(String browserName, Method testMethod) {
    	//Chromedriver
        logger = extent.createTest(testMethod.getName());
        setUpDriver(browserName);
        driver.manage().window().maximize();
        driver.get(CC_Parametros.url);
        driver.manage().timeouts().pageLoadTimeout(45, TimeUnit.SECONDS);
        driver.manage().timeouts().implicitlyWait(45, TimeUnit.SECONDS);
    }

    @AfterMethod
    public void afterMethodMethod(ITestResult result) throws IOException {
    	//Etapas de los resultados.
        if (result.getStatus() == ITestResult.SUCCESS) {
        	logger.assignAuthor(CC_Parametros.nombreAutomatizador);
            String methodName = result.getMethod().getMethodName();
            String logText = "Test Case: " + methodName + " Pasa-OK";
            Markup m = MarkupHelper.createLabel(logText, ExtentColor.GREEN);
            logger.log(Status.PASS, m);
            
            //Leer archivo Paso donde est� el nombre de la imagen de la Evidencia
            String archivoPaso1 = CC_Parametros.gloDir + File.separator + "screenshots" + File.separator + "passed" + File.separator + "Archivo_Paso.txt";
            File archivoPaso2 = new File(archivoPaso1);
			BufferedReader archivoLeer = new BufferedReader(new FileReader(archivoPaso2));
			
			String fileName = archivoLeer.readLine();
			archivoLeer.close();            
            //Fin
            
			
			
            logger.addScreenCaptureFromPath(fileName, methodName);
        } else if (result.getStatus() == ITestResult.FAILURE) {
        	logger.assignAuthor(CC_Parametros.nombreAutomatizador);
            String methodName = result.getMethod().getMethodName();
            String logText = "Test Case: " + methodName + " Falla";
            Markup m = MarkupHelper.createLabel(logText, ExtentColor.RED);
            logger.log(Status.FAIL, m);
        } else if (result.getStatus() == ITestResult.SKIP) {
        	logger.assignAuthor(CC_Parametros.nombreAutomatizador);
            String methodName = result.getMethod().getMethodName();
            String logText = "Test Case: " + methodName + " Saltado";
            Markup m = MarkupHelper.createLabel(logText, ExtentColor.AMBER);
            logger.log(Status.SKIP, m);
        }
        
        driver.quit();
    }

    @AfterTest
    public void afterTestMethod() {
        extent.flush();
    }

    public void setUpDriver(String browserName){
        if (browserName.equalsIgnoreCase("chrome")) {
            // Establecer la ruta del driver de Chrome
            System.setProperty("webdriver.chrome.driver", CC_Parametros.gloDir + File.separator + "drivers" + File.separator + "chromedriver.exe");

            // Configurar ChromeOptions
            ChromeOptions options = new ChromeOptions();

            // Añadir flags para evitar alertas de seguridad
            options.addArguments("--ignore-certificate-errors");
            options.addArguments("--allow-insecure-localhost");
            options.addArguments("--disable-client-side-phishing-detection");
            options.addArguments("--disable-extensions");
            options.addArguments("--disable-popup-blocking");
            options.addArguments("--test-type");
            options.addArguments("--disable-features=IsolateOrigins,site-per-process");
            options.addArguments("--disable-features=PasswordManager");
            options.addArguments("--window-size=1920,1200");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--incognito");
            options.addArguments("--disable-blink-features=AutomationControlled");

            // Configuración para evitar que Chrome detecte que está siendo controlado por WebDriver
            options.setExperimentalOption("excludeSwitches", Collections.singletonList("enable-automation"));
            options.setExperimentalOption("useAutomationExtension", false);

            // Configurar el comportamiento de las alertas inesperadas
            options.setCapability(CapabilityType.UNEXPECTED_ALERT_BEHAVIOUR, UnexpectedAlertBehaviour.IGNORE);

            // Verificar si se desea ejecutar en modo visible o headless
            //if (!CC_Test.gloVerFlujo.equals("S")) {
            //    options.addArguments("--headless", "--disable-gpu");
            //}

            // Crear el WebDriver con las opciones configuradas (siempre)
            driver = new ChromeDriver(options);
        }
        
        
    }
    @AfterTest
    public void teardown() {
        if (GG_BaseTest.extent != null) {
            GG_BaseTest.extent.flush(); // Finaliza y guarda el reporte
        }

        if (GG_BaseTest.driver != null) {
            GG_BaseTest.driver.quit(); // Cierra el navegador
        }
    }

}
