class Locators {
    text_input = {
        css: "#my-text-id",
                xpath: "//*[@id='my-text-id']"
    };

    password = {
        css: "input[name='my\\2014password']",
                xpath: "//input[@name='my—password']"
    };

    textarea = {
        css: "textarea[name='my\\2014textarea']",
                xpath: "//textarea[@name='my—textarea']"
    };

    disabled_input = {
        css: "input[name='my\\2014disabled']",
                xpath: "//input[@name='my—disabled']"
    };

    readonly_input = {
        css: "input[name='my-readonly']",
                xpath: "//input[@name='my-readonly']"
    };

    dropdown_select = {
        css: "select[name='my-select']",
                xpath: "//select[@name='my-select']"
    };

    dropdown_datalist = {
        css: "input[name='my-datalist']",
                xpath: "//input[@name='my-datalist']"
    };

    file_input = {
        css: "input[type='file'][name='my-file']",
                xpath: "//input[@type='file' and @name='my-file']"
    };

    default_checkbox = {
        css: "#my-check-2",
                xpath: "//input[@id='my-check-2']"
    };

    default_radio = {
        css: "#my-radio-2",
                xpath: "//input[@id='my-radio-2']"
    };

    submit = {
        css: "button.btn.btn-outline-primary.mt-3",
                xpath: "//button[contains(@class, 'btn') and contains(@class, 'btn-outline-primary') and contains(@class, 'mt-3')]"
    };

    color_picker = {
        css: "input[type='color'][name='my-colors']",
                xpath: "//input[@type='color' and @name='my-colors']"
    };

    date_picker = {
        css: "input[type='date'][name='my-date']",
                xpath: "//input[@type='date' and @name='my-date']"
    };

    example_range = {
        css: "input[type='range'][name='my-range']",
                xpath: "//input[@type='range' and @name='my-range']"
    };
}

