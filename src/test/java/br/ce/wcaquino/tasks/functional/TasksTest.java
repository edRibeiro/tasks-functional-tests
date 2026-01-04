package br.ce.wcaquino.tasks.functional;

import java.util.concurrent.TimeUnit;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TasksTest {

    private WebDriver driver;

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        driver.navigate().to("http://127.0.0.1:8001/tasks");
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void deveSalvarTarefaComSucesso() {
        driver.findElement(By.id("addTodo")).click();
        driver.findElement(By.id("task")).sendKeys("Teste via Selenium");
        driver.findElement(By.id("dueDate")).sendKeys("10/10/2030");
        driver.findElement(By.id("saveButton")).click();

        String message = driver.findElement(By.id("message")).getText();
        Assert.assertEquals("Success!", message);
    }
    
    @Test
    public void naoDeveSalvarTarefaSemDescricao() {
        driver.findElement(By.id("addTodo")).click();
        driver.findElement(By.id("dueDate")).sendKeys("10/10/2030");
        driver.findElement(By.id("saveButton")).click();

        String message = driver.findElement(By.id("message")).getText();
        Assert.assertEquals("Fill the task description.", message);
    }
    
    @Test
    public void naoDeveSalvarTarefaSemData() {
        driver.findElement(By.id("addTodo")).click();
        driver.findElement(By.id("task")).sendKeys("Teste via Selenium");
        driver.findElement(By.id("saveButton")).click();

        String message = driver.findElement(By.id("message")).getText();
        Assert.assertEquals("Fill the due date.", message);
    }
    
    @Test
    public void naoDeveSalvarTarefaComDataPassada() {
        driver.findElement(By.id("addTodo")).click();
        driver.findElement(By.id("task")).sendKeys("Teste via Selenium");
        driver.findElement(By.id("dueDate")).sendKeys("10/10/2020");
        driver.findElement(By.id("saveButton")).click();

        String message = driver.findElement(By.id("message")).getText();
        Assert.assertEquals("Due date must not be in past", message);
    }
}

