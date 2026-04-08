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

Mobile.tap(findTestObject('Object Repository/Registration Page/android.widget.TextView - Register'), 0)

Mobile.sendKeys(findTestObject('Object Repository/Registration Page/android.widget.EditText - Enter your first name'), 'ban')

Mobile.sendKeys(findTestObject('Object Repository/Registration Page/android.widget.EditText - Enter your last name'), 'test')

Mobile.tap(findTestObject('Object Repository/Registration Page/android.widget.TextView - Select your date of birth'), 0)

Mobile.tap(findTestObject('Object Repository/Registration Page/android.widget.Button - Confirm'), 0)

Mobile.sendKeys(findTestObject('Object Repository/Registration Page/android.widget.EditText - Enter zip code'), '95220')

Mobile.sendKeys(findTestObject('Object Repository/Registration Page/android.widget.EditText - Choose a username (4-16 characters)'), 
    'bantest')

Mobile.hideKeyboard()

Mobile.setEncryptedText(findTestObject('Registration Page/android.widget.EditText - Create a strong password'), '1Qs6YU4nMB4tIjyx6VauKQ==', 
    0)

Mobile.setEncryptedText(findTestObject('Registration Page/android.widget.EditText - Re-enter your password'), '1Qs6YU4nMB4tIjyx6VauKQ==', 
    0)

Mobile.tap(findTestObject('Registration Page/android.widget.TextView - Create Account'), 0)

