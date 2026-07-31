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

WebUI.callTestCase(findTestCase('Pharmacy ID Screen/Verify Valid Pharmacy ID'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Login Screen/Verify Correct Login Successfully'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Dashboard Screen/Access Staff Info'), [:], FailureHandling.STOP_ON_FAILURE)

Mobile.verifyElementVisible(findTestObject('Staff Info/Staff Name'), 0)

Mobile.verifyElementVisible(findTestObject('Staff Info/Staff Position'), 0)

Mobile.tap(findTestObject('Staff Info/Staff Name'), 0)

Mobile.verifyElementVisible(findTestObject('Staff Info/Staff Name'), 0)

Mobile.verifyElementVisible(findTestObject('Staff Info/Verify Staff Details Screen'), 0)

Mobile.verifyElementVisible(findTestObject('Staff Info/Staff Position'), 0)

Mobile.verifyElementVisible(findTestObject('Staff Info/Verify Staff Gender'), 0)

Mobile.verifyElementVisible(findTestObject('Staff Info/Verify Staff Zipcode'), 0)

Mobile.tap(findTestObject('Dashboard/Home'), 0)

