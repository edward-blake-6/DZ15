class locators {
    text_input = $x("//*[@id='my-text-id']");
    password = $x("//input[@name='my—password']")
    Textarea = $x("//textarea[@name='my—textarea']")
    Disabled_input = $x("//input[@name='my—disabled']")
    Readonly_input = $$("input[name='my-readonly']")
    Dropdown_select = $x("//select[@name='my-select']");
    Dropdown_datalist = $x("//input[@name='my-datalist']");
    File_input = $x("//input[@name='my-file']");
    Default_checkbox = $x("//input[@id='my-check-2']");
    Default_radio = $x("//input[@id='my-radio-2']");
    Submit = $x("//button[contains(@class, 'btn btn-outline-primary mt-3')]");
    Color_picker = $x("//input[@name='my-colors']");
    Date_picker = $x("//input[@name='my-date']");
    Example_range = $x("//input[@name='my-range']");

}
