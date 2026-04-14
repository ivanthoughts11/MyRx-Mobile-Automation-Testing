import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

Mobile.startApplication('C:\\Users\\ivanb\\Downloads\\MyRx.v1.7.apk', true)

Mobile.tap(findTestObject('Pharmacy Login/android.widget.Button - OK'), 0)

Mobile.sendKeys(findTestObject('Pharmacy Login/android.widget.EditText - Pharmacy ID'), '1001250')

Mobile.tap(findTestObject('Pharmacy Login/android.widget.TextView - SUBMIT'), 0)

Mobile.sendKeys(findTestObject('Login Page/android.widget.EditText - Username'), 'test123')

Mobile.setEncryptedText(findTestObject('Login Page/android.widget.EditText - Password'), 'cvW8qx4B2o3F4VwP/kNsqA==', 0)

Mobile.tap(findTestObject('Login Page/android.widget.TextView - LOGIN'), 0)

Mobile.checkElement(findTestObject('Login Page/android.widget.TextView - Invalid Username or Password'), 0)

Mobile.getText(findTestObject('Login Page/android.widget.TextView - Invalid Username or Password'), 0)

