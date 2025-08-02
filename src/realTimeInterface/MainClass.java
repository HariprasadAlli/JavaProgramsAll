package realTimeInterface;

public class MainClass {
	public static void main(String args[]) {
		MobileRechargeLP Desktop = new MobileRechargeDesktopLP();
		MobileRechargeLP Android = new MobileRechargeAndroidLP();
		
		Desktop.clickOnAmazonPay();
		Desktop.clcikOnMobileRecharge();
		
		Android.clickOnAmazonPay();
		Android.clcikOnMobileRecharge();
	}

}
