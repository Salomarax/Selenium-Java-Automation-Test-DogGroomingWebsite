package main.java.pageEvents;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import main.java.pageObjects.CC_Localizadores;
import main.java.utils.GG_ElementFetch;
import main.java.utils.GG_Eventos;
import main.java.utils.GG_Utils;
import main.java.utils.GG_Validations;
import test.java.carritocompras.CC_Test;

//En esta clase se ejecutan los Pasos de la Página.

public class CC_PasosFuncionales extends CC_Test {

    public CC_PasosFuncionales(WebDriver driver) {
        CC_Test.driver = driver;
    }

    public static void agregarBanoYPeinado() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 20);
        GG_ElementFetch elementFetch = new GG_ElementFetch();

        WebElement btnAgregar = elementFetch.getWebElement("XPATH", CC_Localizadores.btnAgregarBaYPe);
        wait.until(ExpectedConditions.elementToBeClickable(btnAgregar));
        GG_Eventos.clickButton(btnAgregar);
        Thread.sleep(1000);
    }

    public static void buscarCorteYAgregarItems() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 20);
        GG_ElementFetch elementFetch = new GG_ElementFetch();

        WebElement inputBusqueda = elementFetch.getWebElement("XPATH", CC_Localizadores.inputSearchBar);
        WebElement btnBuscar = elementFetch.getWebElement("XPATH", CC_Localizadores.inputSearchBtn);

        String palabra = "cort";
        for (char letra : palabra.toCharArray()) {
            inputBusqueda.sendKeys(String.valueOf(letra));
            Thread.sleep(500);
        }

        Thread.sleep(3000);
        GG_Eventos.clickButton(btnBuscar);
        Thread.sleep(2000);

        WebElement btnBanoCorte = elementFetch.getWebElement("XPATH", CC_Localizadores.btnAgregarBaYCort);
        wait.until(ExpectedConditions.elementToBeClickable(btnBanoCorte));
        GG_Eventos.clickButton(btnBanoCorte);
        Thread.sleep(1000);

        WebElement btnCorteUnas = elementFetch.getWebElement("XPATH", CC_Localizadores.btnAgregarCortU);
        wait.until(ExpectedConditions.elementToBeClickable(btnCorteUnas));
        GG_Eventos.clickButton(btnCorteUnas);
        Thread.sleep(500);
        GG_Eventos.clickButton(btnCorteUnas);
        Thread.sleep(1000);
    }

    public static void verResumenCarrito() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 20);
        GG_ElementFetch elementFetch = new GG_ElementFetch();

        WebElement iconoCarrito = elementFetch.getWebElement("XPATH", CC_Localizadores.btnCarroCompras);
        wait.until(ExpectedConditions.elementToBeClickable(iconoCarrito));
        GG_Eventos.clickButton(iconoCarrito);
        Thread.sleep(1000);

        driver.switchTo().alert().accept();
        Thread.sleep(1000);

        WebElement btnBolsa = elementFetch.getWebElement("XPATH", CC_Localizadores.btnBolsaCompras);
        wait.until(ExpectedConditions.elementToBeClickable(btnBolsa));
        GG_Eventos.clickButton(btnBolsa);
        Thread.sleep(2000);
    }

    public static void editarCarrito() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 20);
        GG_ElementFetch elementFetch = new GG_ElementFetch();

        WebElement btnEliminar = elementFetch.getWebElement("XPATH", CC_Localizadores.btnEliminar);
        wait.until(ExpectedConditions.elementToBeClickable(btnEliminar));
        GG_Eventos.clickButton(btnEliminar);
        Thread.sleep(1000);

        WebElement btnRestar = elementFetch.getWebElement("XPATH", CC_Localizadores.btnRestarUno);
        wait.until(ExpectedConditions.elementToBeClickable(btnRestar));
        GG_Eventos.clickButton(btnRestar);
        Thread.sleep(1000);
    }

    public static void finalizarReserva(
        String clientName,
        String fecha,
        String profesional,
        String petName,
        String petAge,
        String time,
        String breed
    ) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 20);
        GG_ElementFetch elementFetch = new GG_ElementFetch();

        WebElement btnIrReservar = elementFetch.getWebElement("XPATH", CC_Localizadores.btnIrReservar);
        wait.until(ExpectedConditions.elementToBeClickable(btnIrReservar));
        GG_Eventos.clickButton(btnIrReservar);
        Thread.sleep(2000);

        // Simular llenado lento
        WebElement input;

        input = elementFetch.getWebElement("XPATH", CC_Localizadores.inputName);
        for (char c : clientName.toCharArray()) {
            input.sendKeys(String.valueOf(c));
            Thread.sleep(200);
        }

        input = elementFetch.getWebElement("XPATH", CC_Localizadores.dateReserva);
        input.clear();
        input.sendKeys(fecha);
        Thread.sleep(500);

        WebElement prof = elementFetch.getWebElement("XPATH", CC_Localizadores.inputProf);
        prof.sendKeys(profesional);
        Thread.sleep(500);

        input = elementFetch.getWebElement("XPATH", CC_Localizadores.inputPetName);
        for (char c : petName.toCharArray()) {
            input.sendKeys(String.valueOf(c));
            Thread.sleep(200);
        }

        input = elementFetch.getWebElement("XPATH", CC_Localizadores.inputPetAge);
        for (char c : petAge.toCharArray()) {
            input.sendKeys(String.valueOf(c));
            Thread.sleep(200);
        }

        WebElement timeElement = elementFetch.getWebElement("XPATH", CC_Localizadores.inputYearsMonths);
        timeElement.sendKeys(time);
        Thread.sleep(500);

        input = elementFetch.getWebElement("XPATH", CC_Localizadores.inputPetBreed);
        for (char c : breed.toCharArray()) {
            input.sendKeys(String.valueOf(c));
            Thread.sleep(200);
        }

        WebElement finalizar = elementFetch.getWebElement("XPATH", CC_Localizadores.btnFinReserva);
        wait.until(ExpectedConditions.elementToBeClickable(finalizar));
        GG_Eventos.clickButton(finalizar);
        Thread.sleep(3000);
    }
} 
