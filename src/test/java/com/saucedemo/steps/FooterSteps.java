package com.saucedemo.steps;

import com.saucedemo.pages.FooterPage;
import com.saucedemo.webdriverutilities.WebDrv;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import java.util.List;


public class FooterSteps {
    private FooterPage footerPage;

    public FooterSteps(FooterPage footerPage) {
        this.footerPage = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), FooterPage.class);
    }


    @Then("I should see the following social media links:")
    public void i_should_see_the_following_social_media_links(DataTable dataTable) throws Exception {
        List<String> expectedLinks = dataTable.asList(String.class);
        List<String> actualLinks = this.footerPage.getSocialMediaLinks();
        System.out.println(expectedLinks);
        System.out.println(actualLinks);
    }

    @Then("I should see the copyright information {string}")
    public void i_should_see_the_copyright_information(String expectedCopyright) {
        String actualCopyright = this.footerPage.getCopyrightInfo();
        Assert.assertEquals(expectedCopyright, actualCopyright, "Copyright information does not match");
    }

    @Then("I should see the footer robot image source {string}")
    public void i_should_see_the_footer_robot_image_source(String expectedImageSrc) {
        String actualImageSrc = this.footerPage.getFooterRobotImageSrc();
        Assert.assertTrue(expectedImageSrc.contains(actualImageSrc), "Footer robot image source does not match");
    }

}
