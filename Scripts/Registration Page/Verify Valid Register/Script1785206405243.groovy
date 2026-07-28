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

Mobile.startApplication('C:\\Users\\ivanb\\Downloads\\app-release.v2.apk', false)

Mobile.sendKeys(findTestObject('Splash Screen/Pharmacy ID field'), '0050867')

Mobile.tap(findTestObject('Splash Screen/Submit'), 0)

Mobile.verifyElementVisible(findTestObject('Splash Screen/Welcome Back Login'), 0)

Mobile.tap(findTestObject('Login Page/Register'), 0)

Mobile.verifyElementVisible(findTestObject('Object Repository/Registration Page/android.widget.TextView - Create Account'), 
    0)

Mobile.sendKeys(findTestObject('Object Repository/Registration Page/android.widget.EditText - First Name (1)'), 'testban')

Mobile.sendKeys(findTestObject('Object Repository/Registration Page/android.widget.EditText - Last Name'), 'patient')

Mobile.tap(findTestObject('Object Repository/Registration Page/android.widget.TextView - Birth Date'), 0)

Mobile.tap(findTestObject('Registration Page/android.widget.TextView - 1'), 0)

Mobile.sendKeys(findTestObject('Object Repository/Registration Page/android.widget.EditText - ZIP Code'), '6021')

Mobile.sendKeys(findTestObject('Object Repository/Registration Page/android.widget.EditText - Username'), 'testban')

Mobile.setEncryptedText(findTestObject('Object Repository/Registration Page/android.widget.EditText - Password'), 'xawWuIhk6etPedhpFV8rAQ==', 
    0)

Mobile.setEncryptedText(findTestObject('Object Repository/Registration Page/android.widget.EditText - Confirm Password'), 
    'xawWuIhk6etPedhpFV8rAQ==', 0)

Mobile.tap(findTestObject('Registration Page/Register Button'), 0)

