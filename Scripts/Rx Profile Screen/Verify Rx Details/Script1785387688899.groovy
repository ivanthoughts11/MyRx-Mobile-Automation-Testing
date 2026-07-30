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

Mobile.doubleTap(findTestObject('Rx Profile/Rx1 name'), 0)

Mobile.verifyElementVisible(findTestObject('Rx Medication Info/Verify Medication Info Screen'), 0)

Mobile.verifyElementVisible(findTestObject('Rx Medication Info/Verify Rx Number'), 0)

Mobile.verifyElementVisible(findTestObject('Rx Medication Info/Verify Drug Name'), 0, FailureHandling.STOP_ON_FAILURE)

Mobile.verifyElementVisible(findTestObject('Rx Medication Info/Verify Fill Quantity'), 0)

Mobile.verifyElementVisible(findTestObject('Rx Medication Info/Verify Day Supply'), 0)

Mobile.verifyElementVisible(findTestObject('Rx Medication Info/Verify Sig'), 0)

Mobile.verifyElementVisible(findTestObject('Rx Medication Info/Verify Prescribed date'), 0)

Mobile.verifyElementVisible(findTestObject('Rx Medication Info/Verify Doctor'), 0)

Mobile.verifyElementVisible(findTestObject('Rx Medication Info/Verify Refill'), 0)

Mobile.tap(findTestObject('Dashboard/Home'), 0)

