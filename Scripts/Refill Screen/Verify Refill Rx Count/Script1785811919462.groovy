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

Mobile.tap(findTestObject('Refill Screen/Start refill button'), 0)

Mobile.verifyElementVisible(findTestObject('Refill Screen/Send Refill Request Button'), 0)

Mobile.verifyElementVisible(findTestObject('Refill Screen/Rx1'), 0)

Mobile.verifyElementVisible(findTestObject('Refill Screen/Rx2'), 0)

Mobile.verifyElementVisible(findTestObject('Refill Screen/Rx3'), 0)

Mobile.verifyElementVisible(findTestObject('Refill Screen/0 selected'), 0)

Mobile.tap(findTestObject('Refill Screen/Rx1'), 0)

Mobile.verifyElementVisible(findTestObject('Refill Screen/1 selected'), 0)

Mobile.verifyElementVisible(findTestObject('Refill Screen/Request Summary 1'), 0)

Mobile.tap(findTestObject('Refill Screen/Rx2'), 0)

Mobile.verifyElementVisible(findTestObject('Refill Screen/2 selected'), 0)

Mobile.verifyElementVisible(findTestObject('Refill Screen/Request Summary 2'), 0)

Mobile.tap(findTestObject('Refill Screen/Rx3'), 0)

Mobile.verifyElementVisible(findTestObject('Refill Screen/3 selected'), 0)

Mobile.verifyElementVisible(findTestObject('Refill Screen/Request Summary 3'), 0)

