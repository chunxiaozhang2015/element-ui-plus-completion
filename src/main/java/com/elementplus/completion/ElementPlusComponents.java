package com.elementplus.completion;

import java.util.*;

public class ElementPlusComponents {

    public static final Map<String, ComponentInfo> COMPONENTS = new HashMap<>();
    public static final List<String> ICONS = Arrays.asList(
            "Plus", "Minus", "PlusFilled", "MinusFilled",
            "Search", "Edit", "Delete", "Check", "Close",
            "Upload", "Download", "Link", "Picture", "PictureFilled",
            "Camera", "VideoCamera", "Microphone", "Clock", "Timer",
            "Calendar", "View", "Hide", "Lock", "Unlock",
            "Key", "Refresh", "Setting", "Share", "Flag",
            "Star", "StarFilled", "Heart", "HeartFilled",
            "Location", "LocationInformation", "Phone", "Message",
            "ChatDotRound", "ChatLineSquare", "ChatLineRound", "ChatSquare",
            "Document", "DocumentAdd", "DocumentCopy", "Tickets",
            "Folder", "FolderOpened", "FolderAdd", "Files",
            "Grid", "Menu", "Operation", "Tools", "SetUp",
            "Brush", "Histogram", "TrendCharts", "DataAnalysis",
            "PieChart", "Monitor", "Cellphone", "VideoPlay", "VideoPause",
            "Bell", "Mute", "Mic", "MicFilled", "Speaker",
            "ArrowUp", "ArrowDown", "ArrowLeft", "ArrowRight",
            "ArrowUpBold", "ArrowDownBold", "ArrowLeftBold", "ArrowRightBold",
            "CaretTop", "CaretBottom", "CaretLeft", "CaretRight",
            "DArrowLeft", "DArrowRight", "Top", "Bottom",
            "Back", "Right", "Select", "Indeterminate",
            "InfoFilled", "SuccessFilled", "WarningFilled", "ErrorFilled",
            "QuestionFilled", "Remove", "CircleCheck", "CircleClose",
            "Promotion", "Man", "Woman", "Ticket", "OfficeBuilding",
            "School", "House", "ShoppingCart", "ShoppingBag", "ShoppingTrolley",
            "Coin", "Money", "CreditCard", "Wallet", "Discount",
            "Box", "ShoppingBox", "Van", "Bus", "Truck",
            "Ship", "Airplane", "Train", "Metro", "Place",
            "Guide", "DataLine", "Scale", "Copilot",
            "Aim", "MagicStick", "Prometheus", "Cpu", "Connection",
            "Files", "Suitcase", "SuitcaseLine", "Coordinate", "MapLocation",
            "CalendarPlus", "CalendarCheck", "Calendar", "Bucket",
            "Sunny", "Moon", "Cloudy", "Lightning", "Pouring",
            "Umbrella", "Watermelon", "Grape", "Pear", "Apple",
            "Orange", "Sugar", "NoSmoking", "Smoking",
            "Mug", "GobletFull", "Goblet", "Bowl", "KnifeFork",
            "SugarFilled", "IceCream", "IceCreamRound", "Lollipop",
            "Coffee", "Tea", "IceTea", "MilkTea", "Fruit",
            "IceCreamSquare", "Buffet", "Dish", "DishDot", "Tableware"
    );

    static {

        List<ComponentAttribute> btnAttributes = new ArrayList<>();
        btnAttributes.add(new ComponentAttribute("size", "尺寸", "enum", "-"));
        btnAttributes.add(new ComponentAttribute("type", "按钮类型，在设置color时，后者优先。", "enum", "-"));
        btnAttributes.add(new ComponentAttribute("plain", "是否为朴素按钮", "boolean", "false"));
        btnAttributes.add(new ComponentAttribute("text", "是否为文字按钮", "boolean", "false"));
        btnAttributes.add(new ComponentAttribute("bg", "是否显示文字按钮背景颜色", "boolean", "false"));
        btnAttributes.add(new ComponentAttribute("link", "是否为链接按钮", "boolean", "false"));
        btnAttributes.add(new ComponentAttribute("round", "是否为圆角按钮", "boolean", "false"));
        btnAttributes.add(new ComponentAttribute("circle", "是否为圆形按钮", "boolean", "false"));
        btnAttributes.add(new ComponentAttribute("dashed", "是否为虚线按钮", "boolean", "false"));
        btnAttributes.add(new ComponentAttribute("loading", "是否为加载中状态", "boolean", "false"));
        btnAttributes.add(new ComponentAttribute("loading-icon", "自定义加载中状态图标组件", "string/component", "Loading"));
        btnAttributes.add(new ComponentAttribute("disabled", "按钮是否为禁用状态", "boolean", "false"));
        btnAttributes.add(new ComponentAttribute("icon", "图标组件", "string/component", "-"));
        btnAttributes.add(new ComponentAttribute("autofocus", "原生 autofocus 属性", "boolean", "false"));
        btnAttributes.add(new ComponentAttribute("native-type", "原生 type 属性", "enum", "button"));
        btnAttributes.add(new ComponentAttribute("auto-insert-space", "两个中文字符之间自动插入空格(仅当文本长度为 2 且所有字符均为中文时才生效)", "boolean", "false"));
        btnAttributes.add(new ComponentAttribute("color", "自定义按钮颜色, 并自动计算 hover 和 active 触发后的颜色", "string", "-"));
        btnAttributes.add(new ComponentAttribute("dark", "dark 模式, 意味着自动设置 color 为 dark 模式的颜色", "boolean", "false"));
        btnAttributes.add(new ComponentAttribute("tag", "自定义元素标签", "string/component", "button"));

        List<ComponentEvent> btnEvents = new ArrayList<>();
        btnEvents.add(new ComponentEvent("click", "点击", "Function"));
        btnEvents.add(new ComponentEvent("focus", "获得焦点", "Function"));
        btnEvents.add(new ComponentEvent("blur", "失去焦点", "Function"));

        addComponent("el-button", "按钮", "<el-button>按钮文字</el-button>", btnAttributes, btnEvents);

        List<ComponentAttribute> inputAttributes = new ArrayList<>();
        inputAttributes.add(new ComponentAttribute("type", "输入类型", "string", "text"));
        inputAttributes.add(new ComponentAttribute("model-value/v-model", "绑定值", "string/number", "-"));
        inputAttributes.add(new ComponentAttribute("model-modifiers", "v-model修饰符", "Object", "-"));
        inputAttributes.add(new ComponentAttribute("placeholder", "输入框占位文本", "string", "-"));
        inputAttributes.add(new ComponentAttribute("disabled", "是否禁用", "boolean", "false"));
        inputAttributes.add(new ComponentAttribute("clearable", "是否显示清除按钮，只有当 type 不是 textarea时生效", "boolean", "false"));
        inputAttributes.add(new ComponentAttribute("show-password", "是否显示切换密码图标", "boolean", "false"));
        inputAttributes.add(new ComponentAttribute("maxlength", "原生属性，最大输入长度", "string/number", "-"));
        inputAttributes.add(new ComponentAttribute("prefix-icon", "自定义前缀图标", "string/component", "-"));
        inputAttributes.add(new ComponentAttribute("suffix-icon", "自定义后缀图标", "string/component", "-"));


        inputAttributes.add(new ComponentAttribute("rows", "输入框行数，仅 type 为 'textarea' 时有效", "number", "-"));
        inputAttributes.add(new ComponentAttribute("autosize", "textarea 高度是否自适应，仅 type 为 'textarea' 时生效。 可以接受一个对象，比如: { minRows: 2, maxRows: 6 }", "boolean/onject", "-"));
        inputAttributes.add(new ComponentAttribute("autocomplete", "原生 autocomplete 属性", "string", "off"));
        inputAttributes.add(new ComponentAttribute("name", "等价于原生 input name 属性", "string", "-"));
        inputAttributes.add(new ComponentAttribute("readonly", "原生 readonly 属性，是否只读", "boolean", "false"));
        inputAttributes.add(new ComponentAttribute("max", "原生 max 属性，设置最大值", "-", ""));
        inputAttributes.add(new ComponentAttribute("min", "原生min属性，设置最小值", "-", ""));
        inputAttributes.add(new ComponentAttribute("step", "原生属性，设置输入字段的合法数字间隔", ":::", "-"));
        inputAttributes.add(new ComponentAttribute("resize", "控制是否能被用户缩放", "enum", "-"));
        inputAttributes.add(new ComponentAttribute("label", "等价于原生 input aria-label 属性", "enum", "-"));
        inputAttributes.add(new ComponentAttribute("input-style", "input 元素或 textarea 元素的 style", "string/object", "{}"));
        inputAttributes.add(new ComponentAttribute("class", "css类", "string", "-"));

        List<ComponentEvent> inputEvents = new ArrayList<>();
        inputEvents.add(new ComponentEvent("focus", "当选择器的输入框获得焦点时触发", "Function(event: FocusEvent) => void"));
        inputEvents.add(new ComponentEvent("blur", "当选择器的输入框失去焦点时触发", "Function(event: FocusEvent) => void"));
        inputEvents.add(new ComponentEvent("change", "仅当 modelValue 改变时，当输入框失去焦点或用户按Enter时触发", "Function(value: string | number, evt?: Event) => void"));
        inputEvents.add(new ComponentEvent("input", "在 Input 值改变时触发", "Function(value: string | number) => void"));
        inputEvents.add(new ComponentEvent("clear", "在点击由 clearable 属性生成的清空按钮时触发", "Function(evt?: MouseEvent) => void (After version 2.13.4, the evt parameter can be received)"));

        addComponent("el-input", "输入框", "<el-input v-model=\"input\" placeholder=\"请输入内容\"></el-input>", inputAttributes, inputEvents);

        // el-select
        List<ComponentAttribute> selectAttributes = new ArrayList<>();
        selectAttributes.add(new ComponentAttribute("v-model", "选中项绑定值", "string/number/boolean/object/array", "-"));
        selectAttributes.add(new ComponentAttribute("placeholder", "占位符，默认为“Select”", "string", "-"));
        selectAttributes.add(new ComponentAttribute("disabled", "是否禁用", "boolean", "false"));
        selectAttributes.add(new ComponentAttribute("multiple", "是否多选", "boolean", "false"));
        selectAttributes.add(new ComponentAttribute("filterable", "Select 组件是否可筛选", "boolean", "false"));
        selectAttributes.add(new ComponentAttribute("clearable", "是否可以清空选项", "boolean", "false"));
        selectAttributes.add(new ComponentAttribute("collapse-tags", "多选时是否将选中值按文字的形式展示", "boolean", "false"));
        selectAttributes.add(new ComponentAttribute("multiple-limit", "multiple 属性设置为true时，代表多选场景下用户最多可以选择的项目数，为 0 则不限制", "number", "0"));
        selectAttributes.add(new ComponentAttribute("autocomplete", "Select 输入框的原生 autocomplete 属性", "string", "off"));
        selectAttributes.add(new ComponentAttribute("automatic-dropdown", "对于不可搜索的 Select，是否在输入框获得焦点后自动弹出选项菜单", "boolean", "false"));
        selectAttributes.add(new ComponentAttribute("filter-method", "自定义筛选方法的第一个参数是当前输入的值。 只有当 filterable 设置为 true 时才会生效。", "Function(query: string) => void", "-"));
        selectAttributes.add(new ComponentAttribute("remote", "其中的选项是否从服务器远程加载", "boolean", "false"));
        selectAttributes.add(new ComponentAttribute("remote-method", "当输入值发生变化时触发的函数。 它的参数就是当前的输入值。 当filterable设置为 true 时才会生效", "Function(query: string) => void", "-"));
        selectAttributes.add(new ComponentAttribute("loading", "是否正在从远程获取数据", "boolean", "false"));
        selectAttributes.add(new ComponentAttribute("loading-text", "从服务器加载数据时显示的文本，默认为“Loading”", "string", "-"));
        selectAttributes.add(new ComponentAttribute("no-match-text", "搜索条件无匹配时显示的文字，也可以使用 empty 插槽设置，默认是 “No matching data'”", "string", "-"));
        selectAttributes.add(new ComponentAttribute("no-data-text", "无选项时显示的文字，也可以使用 empty 插槽设置自定义内容，默认是 “No data”", "string", "-"));
        selectAttributes.add(new ComponentAttribute("popper-class", "为 Select 下拉菜单和标签提示设置自定义类名", "string", "-"));
//        selectAttributes.add(new ComponentAttribute("popper-append-to-body", null, null, "-"));
//        selectAttributes.add(new ComponentAttribute("popper-width", null, null, "-"));


        List<ComponentEvent> selectEvents = new ArrayList<>();
        selectEvents.add(new ComponentEvent("change", "值改变", "Function(value: string | number, evt?: Event) => void"));
        selectEvents.add(new ComponentEvent("visible-change", "可视度改变", "Function(value: string | number, evt?: Event) => void"));
        selectEvents.add(new ComponentEvent("remove-tag", null, null));
        selectEvents.add(new ComponentEvent("clear", null, null));
        selectEvents.add(new ComponentEvent("focus", null, null));
        selectEvents.add(new ComponentEvent("blur", null, null));

        addComponent("el-select", "选择器", "<el-select v-model=\"value\" placeholder=\"请选择\">\n  <el-option label=\"选项1\" value=\"1\"/>\n</el-select>", selectAttributes, selectEvents);

        // el-option
        List<ComponentAttribute> optionAttributes = new ArrayList<>();
        optionAttributes.add(new ComponentAttribute("label", "标签", "string", "-"));
        optionAttributes.add(new ComponentAttribute("value", "选项值", "string", "-"));
        optionAttributes.add(new ComponentAttribute("disabled", "是否禁用", "boolean", "false"));

        List<ComponentAttribute> OptionAttributes = new ArrayList<>();

        addComponent("el-option", "选择器选项", "<el-option label=\"标签\" value=\"值\"/>", optionAttributes);

        // radio
        List<ComponentAttribute> radioButtonAttributes = new ArrayList<>();
        radioButtonAttributes.add(new ComponentAttribute("label", "单选框的 label 如果value没有值， label则作为value使用", "string/number/boolean", ":::"));
        radioButtonAttributes.add(new ComponentAttribute("v-model", "选中项绑定值", "string/number/boolean", "-"));
        radioButtonAttributes.add(new ComponentAttribute("disabled", "是否禁用单选框", "boolean", "false"));
        radioButtonAttributes.add(new ComponentAttribute("border", "是否显示边框", "boolean", "false"));
        radioButtonAttributes.add(new ComponentAttribute("size", "单选框的尺寸", "enum", "-"));
        radioButtonAttributes.add(new ComponentAttribute("name", "原始 name 属性", "string", "-"));
        radioButtonAttributes.add(new ComponentAttribute("value", "单选框的值", "string/number/boolean", ":::"));

        List<ComponentEvent> radioButtonEvents = new ArrayList<>();
        radioButtonEvents.add(new ComponentEvent("change", "绑定值变化时触发的事件", "Function(value: string | number | boolean) => void"));
        addComponent("el-radio", "单选框", "<el-radio v-model=\"radio\" label=\"1\">备选项</el-radio>", radioButtonAttributes, radioButtonEvents);

        List<ComponentAttribute> checkAttributes = new ArrayList<>();
        checkAttributes.add(new ComponentAttribute("label", "选中状态的值，只有在绑定对象类型为 array 时有效。 如果没有 value， label则作为value使用", "string/number/boolean/object", "-"));
        checkAttributes.add(new ComponentAttribute("v-model", "选中项绑定值", "string/number/boolean", "-"));
        checkAttributes.add(new ComponentAttribute("disabled", "是否禁用", "boolean", "false"));
        checkAttributes.add(new ComponentAttribute("size", "Checkbox 的尺寸", "enum,'large' | 'default' | 'small'", "default"));
        checkAttributes.add(new ComponentAttribute("border", "是否显示边框", "boolean", "false"));
        checkAttributes.add(new ComponentAttribute("checked", "当前是否勾选", "boolean", "false"));
        checkAttributes.add(new ComponentAttribute("indeterminate", "设置不确定状态，仅负责样式控制", "boolean", "false"));
        checkAttributes.add(new ComponentAttribute("true-label", "选中时的值", "string/number", "-"));
        checkAttributes.add(new ComponentAttribute("false-label", "没有选中时的值", "string/number", "-"));

        List<ComponentEvent> checkEvents = new ArrayList<>();
        checkEvents.add(new ComponentEvent("change", "当绑定值变化时触发的事件", "Function(value: string | number | boolean) => void"));

        addComponent("el-checkbox", "复选框", "<el-checkbox v-model=\"checked\">备选项</el-checkbox>", checkAttributes, checkEvents);


        // table
        List<ComponentAttribute> tableAttributes = new ArrayList<>();
        tableAttributes.add(new ComponentAttribute("data", "表数据", "array any[]", "[]"));
        tableAttributes.add(new ComponentAttribute("stripe", "是否为斑马纹 table", "boolean", "false"));
        tableAttributes.add(new ComponentAttribute("border", "是否带有纵向边框", "boolean", "false"));
        tableAttributes.add(new ComponentAttribute("height", null, null, null));
        tableAttributes.add(new ComponentAttribute("max-height", null, null, null));
        tableAttributes.add(new ComponentAttribute("fit", null, null, null));
        tableAttributes.add(new ComponentAttribute("show-header", null, null, null));
        tableAttributes.add(new ComponentAttribute("highlight-current-row", null, null, null));
        tableAttributes.add(new ComponentAttribute("current-row-key", null, null, null));
        tableAttributes.add(new ComponentAttribute("row-class-name", null, null, null));
        tableAttributes.add(new ComponentAttribute("row-style", null, null, null));
        tableAttributes.add(new ComponentAttribute("cell-style", null, null, null));
        tableAttributes.add(new ComponentAttribute("header-row-style", null, null, null));
        tableAttributes.add(new ComponentAttribute("header-cell-style", null, null, null));
        tableAttributes.add(new ComponentAttribute("default-expand-all", null, null, null));
        tableAttributes.add(new ComponentAttribute("expand-row-keys", null, null, null));
        tableAttributes.add(new ComponentAttribute("default-sort", null, null, null));
        tableAttributes.add(new ComponentAttribute("tooltip-effect", null, null, null));
        tableAttributes.add(new ComponentAttribute("show-summary", null, null, null));
        tableAttributes.add(new ComponentAttribute("sum-text", null, null, null));
        tableAttributes.add(new ComponentAttribute("summary-method", null, null, null));
        tableAttributes.add(new ComponentAttribute("span-method", null, null, null));
        tableAttributes.add(new ComponentAttribute("empty-text", null, null, null));
        tableAttributes.add(new ComponentAttribute("indent", null, null, null));
        tableAttributes.add(new ComponentAttribute("lazy", null, null, null));
        tableAttributes.add(new ComponentAttribute("load", null, null, null));
        List<ComponentEvent> tableEvents = new ArrayList<>();
        tableEvents.add(new ComponentEvent("select", null, null));
        tableEvents.add(new ComponentEvent("select-all", null, null));
        tableEvents.add(new ComponentEvent("selection-change", null, null));
        tableEvents.add(new ComponentEvent("cell-mouse-enter", null, null));
        tableEvents.add(new ComponentEvent("cell-mouse-leave", null, null));
        tableEvents.add(new ComponentEvent("cell-click", null, null));
        tableEvents.add(new ComponentEvent("cell-dblclick", null, null));
        tableEvents.add(new ComponentEvent("row-click", null, null));
        tableEvents.add(new ComponentEvent("row-dblclick", null, null));
        tableEvents.add(new ComponentEvent("header-click", null, null));
        tableEvents.add(new ComponentEvent("header-contextmenu", null, null));
        tableEvents.add(new ComponentEvent("sort-change", null, null));
        tableEvents.add(new ComponentEvent("filter-change", null, null));
        tableEvents.add(new ComponentEvent("current-change", null, null));
        tableAttributes.add(new ComponentAttribute("header-dragend", null, null, null));
        tableAttributes.add(new ComponentAttribute("expand-change", null, null, null));

        addComponent("el-table", "表格", "<el-table :data=\"tableData\">\n  <el-table-column prop=\"name\" label=\"名称\"/>\n</el-table>", tableAttributes, tableEvents);


        // table-column

        List<ComponentAttribute> tableColumnAttributes = new ArrayList<>();
        tableColumnAttributes.add(new ComponentAttribute("type", null, null, null));
        tableColumnAttributes.add(new ComponentAttribute("index", null, null, null));
        tableColumnAttributes.add(new ComponentAttribute("label", null, null, null));
        tableColumnAttributes.add(new ComponentAttribute("prop", null, null, null));
        tableColumnAttributes.add(new ComponentAttribute("width", null, null, null));
        tableColumnAttributes.add(new ComponentAttribute("min-width", null, null, null));
        tableAttributes.add(new ComponentAttribute("fixed", null, null, null));
        tableColumnAttributes.add(new ComponentAttribute("sortable", null, null, null));
        tableColumnAttributes.add(new ComponentAttribute("resizable", null, null, null));
        tableColumnAttributes.add(new ComponentAttribute("formatter", null, null, null));
        tableAttributes.add(new ComponentAttribute("show-overflow-tooltip", null, null, null));
        tableColumnAttributes.add(new ComponentAttribute("align", null, null, null));
        tableColumnAttributes.add(new ComponentAttribute("header-align", null, null, null));
        tableColumnAttributes.add(new ComponentAttribute("class-name", null, null, null));

        List<ComponentEvent> tableColumnEvents = new ArrayList<>();
        tableColumnEvents.add(new ComponentEvent("header-click", null, null));
        tableColumnEvents.add(new ComponentEvent("resize-proxy-click", null, null));

        addComponent("el-table-column", "表格列", "<el-table-column prop=\"prop\" label=\"列标题\"/>", tableColumnAttributes, tableColumnEvents);

        // tag
        List<ComponentAttribute> tagAttributes = new ArrayList<>();
        tagAttributes.add(new ComponentAttribute("type", null, null, null));
        tagAttributes.add(new ComponentAttribute("closable", null, null, null));
        tagAttributes.add(new ComponentAttribute("hit", null, null, null));
        tagAttributes.add(new ComponentAttribute("color", null, null, null));
        tagAttributes.add(new ComponentAttribute("size", null, null, null));
        tagAttributes.add(new ComponentAttribute("effect", null, null, null));
        tagAttributes.add(new ComponentAttribute("disable-transitions", null, null, null));
        tagAttributes.add(new ComponentAttribute("round", null, null, null));

        List<ComponentEvent> tagEvents = new ArrayList<>();
        tagEvents.add(new ComponentEvent("close", null, null));
        tagEvents.add(new ComponentEvent("click", null, null));

        addComponent("el-tag", "标签", "<el-tag>标签内容</el-tag>", tagAttributes, tagEvents);


        // el-progress 进度条
        List<ComponentAttribute> progressAttributes = new ArrayList<>();
        progressAttributes.add(new ComponentAttribute("percentage", null, null, null));
        progressAttributes.add(new ComponentAttribute("type", null, null, null));
        progressAttributes.add(new ComponentAttribute("stroke-width", null, null, null));
        progressAttributes.add(new ComponentAttribute("color", null, null, null));
        progressAttributes.add(new ComponentAttribute("show-text", null, null, null));
        progressAttributes.add(new ComponentAttribute("text-inside", null, null, null));
        progressAttributes.add(new ComponentAttribute("status", null, null, null));
        progressAttributes.add(new ComponentAttribute("indeterminate", null, null, null));
        progressAttributes.add(new ComponentAttribute("duration", null, null, null));

        List<ComponentEvent> progressEvents = new ArrayList<>();
        progressEvents.add(new ComponentEvent("change", null, null));

        addComponent("el-progress", "进度条", "<el-progress :percentage=\"60\"/>", progressAttributes, progressEvents);

        // el-tree 树形控件
        List<ComponentAttribute> treeAttributes = new ArrayList<>();
        treeAttributes.add(new ComponentAttribute("data", null, null, null));
        treeAttributes.add(new ComponentAttribute("props", null, null, null));
        treeAttributes.add(new ComponentAttribute("node-key", null, null, null));
        treeAttributes.add(new ComponentAttribute("highlight-current", null, null, null));
        treeAttributes.add(new ComponentAttribute("default-expand-all", null, null, null));
        treeAttributes.add(new ComponentAttribute("expand-on-click-node", null, null, null));
        treeAttributes.add(new ComponentAttribute("auto-expand-parent", null, null, null));
        treeAttributes.add(new ComponentAttribute("default-expanded-keys", null, null, null));
        treeAttributes.add(new ComponentAttribute("default-checked-keys", null, null, null));
        treeAttributes.add(new ComponentAttribute("show-checkbox", null, null, null));
        treeAttributes.add(new ComponentAttribute("check-strictly", null, null, null));
        treeAttributes.add(new ComponentAttribute("filter-node-method", null, null, null));
        treeAttributes.add(new ComponentAttribute("accordion", null, null, null));
        treeAttributes.add(new ComponentAttribute("indent", null, null, null));
        treeAttributes.add(new ComponentAttribute("lazy", null, null, null));
        treeAttributes.add(new ComponentAttribute("load", null, null, null));

        List<ComponentEvent> treeEvents = new ArrayList<>();
        treeEvents.add(new ComponentEvent("node-click", null, null));
        treeEvents.add(new ComponentEvent("node-contextmenu", null, null));
        treeEvents.add(new ComponentEvent("check-change", null, null));
        treeEvents.add(new ComponentEvent("check", null, null));
        treeEvents.add(new ComponentEvent("current-change", null, null));
        treeEvents.add(new ComponentEvent("node-expand", null, null));
        treeEvents.add(new ComponentEvent("node-collapse", null, null));
        treeEvents.add(new ComponentEvent("node-drag-start", null, null));
        treeEvents.add(new ComponentEvent("node-drag-end", null, null));
        treeEvents.add(new ComponentEvent("node-drop", null, null));

        addComponent("el-tree", "树形控件", "<el-tree :data=\"data\" :props=\"defaultProps\"/>", treeAttributes, treeEvents);

        // el-pagination 分页
        List<ComponentAttribute> paginationAttributes = new ArrayList<>();
        paginationAttributes.add(new ComponentAttribute("total", null, null, null));
        paginationAttributes.add(new ComponentAttribute("page-size", null, null, null));
        paginationAttributes.add(new ComponentAttribute("pager-count", null, null, null));
        paginationAttributes.add(new ComponentAttribute("current-page", null, null, null));
        paginationAttributes.add(new ComponentAttribute("layout", null, null, null));
        paginationAttributes.add(new ComponentAttribute("page-sizes", null, null, null));
        paginationAttributes.add(new ComponentAttribute("popper-class", null, null, null));
        paginationAttributes.add(new ComponentAttribute("prev-text", null, null, null));
        paginationAttributes.add(new ComponentAttribute("next-text", null, null, null));
        paginationAttributes.add(new ComponentAttribute("disabled", null, null, null));
        paginationAttributes.add(new ComponentAttribute("hide-on-single-page", null, null, null));

        List<ComponentEvent> paginationEvents = new ArrayList<>();
        paginationEvents.add(new ComponentEvent("current-change", null, null));
        paginationEvents.add(new ComponentEvent("size-change", null, null));
        paginationEvents.add(new ComponentEvent("prev-click", null, null));
        paginationEvents.add(new ComponentEvent("next-click", null, null));

        addComponent("el-pagination", "分页", "<el-pagination :current-page=\"1\" :total=\"100\"/>", paginationAttributes, paginationEvents);

        // el-menu 导航菜单
        List<ComponentAttribute> menuAttributes = new ArrayList<>();
        menuAttributes.add(new ComponentAttribute("mode", null, null, null));
        menuAttributes.add(new ComponentAttribute("default-active", null, null, null));
        menuAttributes.add(new ComponentAttribute("default-openeds", null, null, null));
        menuAttributes.add(new ComponentAttribute("unique-opened", null, null, null));
        menuAttributes.add(new ComponentAttribute("menu-trigger", null, null, null));
        menuAttributes.add(new ComponentAttribute("collapse", null, null, null));
        menuAttributes.add(new ComponentAttribute("background-color", null, null, null));
        menuAttributes.add(new ComponentAttribute("text-color", null, null, null));
        menuAttributes.add(new ComponentAttribute("active-text-color", null, null, null));
        menuAttributes.add(new ComponentAttribute("ellipsis", null, null, null));
        menuAttributes.add(new ComponentAttribute("ellipsis-icon", null, null, null));

        List<ComponentEvent> menuEvents = new ArrayList<>();
        menuEvents.add(new ComponentEvent("open", null, null));
        menuEvents.add(new ComponentEvent("close", null, null));
        menuEvents.add(new ComponentEvent("select", null, null));

        addComponent("el-menu", "导航菜单", "<el-menu default-active=\"1\">\n  <el-menu-item index=\"1\">导航</el-menu-item>\n</el-menu>", menuAttributes, menuEvents);

        // el-menu-item 菜单项
        List<ComponentAttribute> menuItemAttributes = new ArrayList<>();
        menuItemAttributes.add(new ComponentAttribute("index", null, null, null));
        menuItemAttributes.add(new ComponentAttribute("disabled", null, null, null));
        menuItemAttributes.add(new ComponentAttribute("icon", null, null, null));
        menuItemAttributes.add(new ComponentAttribute("route", null, null, null));

        List<ComponentEvent> menuItemEvents = new ArrayList<>();
        menuItemEvents.add(new ComponentEvent("click", null, null));

        addComponent("el-menu-item", "菜单项", "<el-menu-item index=\"1\">导航</el-menu-item>", menuItemAttributes, menuItemEvents);

        // el-breadcrumb 面包屑
        List<ComponentAttribute> breadcrumbAttributes = new ArrayList<>();
        breadcrumbAttributes.add(new ComponentAttribute("separator", null, null, null));
        breadcrumbAttributes.add(new ComponentAttribute("separator-class", null, null, null));

        addComponent("el-breadcrumb", "面包屑", "<el-breadcrumb separator=\"/\">\n  <el-breadcrumb-item>首页</el-breadcrumb-item>\n</el-breadcrumb>", breadcrumbAttributes, new ArrayList<>());

        // el-breadcrumb-item 面包屑项
        List<ComponentAttribute> breadcrumbItemAttributes = new ArrayList<>();
        breadcrumbItemAttributes.add(new ComponentAttribute("to", null, null, null));
        breadcrumbItemAttributes.add(new ComponentAttribute("replace", null, null, null));

        addComponent("el-breadcrumb-item", "面包屑项", "<el-breadcrumb-item>首页</el-breadcrumb-item>", breadcrumbItemAttributes, new ArrayList<>());

// el-tabs 标签页
        List<ComponentAttribute> tabsAttributes = new ArrayList<>();
        tabsAttributes.add(new ComponentAttribute("v-model", null, null, null));
        tabsAttributes.add(new ComponentAttribute("type", null, null, null));
        tabsAttributes.add(new ComponentAttribute("tab-position", null, null, null));
        tabsAttributes.add(new ComponentAttribute("stretch", null, null, null));
        tabsAttributes.add(new ComponentAttribute("animated", null, null, null));
        tabsAttributes.add(new ComponentAttribute("lazy", null, null, null));

        List<ComponentEvent> tabsEvents = new ArrayList<>();
        tabsEvents.add(new ComponentEvent("tab-click", null, null));
        tabsEvents.add(new ComponentEvent("tab-change", null, null));
        tabsEvents.add(new ComponentEvent("edit", null, null));
        tabsEvents.add(new ComponentEvent("remove-tab", null, null));

        addComponent("el-tabs", "标签页", "<el-tabs v-model=\"activeName\">\n  <el-tab-pane label=\"用户\" name=\"first\"></el-tab-pane>\n</el-tabs>", tabsAttributes, tabsEvents);

// el-tab-pane 标签页面板
        List<ComponentAttribute> tabPaneAttributes = new ArrayList<>();
        tabPaneAttributes.add(new ComponentAttribute("label", null, null, null));
        tabPaneAttributes.add(new ComponentAttribute("name", null, null, null));
        tabPaneAttributes.add(new ComponentAttribute("disabled", null, null, null));
        tabPaneAttributes.add(new ComponentAttribute("closable", null, null, null));
        tabPaneAttributes.add(new ComponentAttribute("lazy", null, null, null));

        List<ComponentEvent> tabPaneEvents = new ArrayList<>();
        tabPaneEvents.add(new ComponentEvent("click", null, null));

        addComponent("el-tab-pane", "标签页面板", "<el-tab-pane label=\"标题\" name=\"name\">内容</el-tab-pane>", tabPaneAttributes, tabPaneEvents);

// el-alert 提示
        List<ComponentAttribute> alertAttributes = new ArrayList<>();
        alertAttributes.add(new ComponentAttribute("title", null, null, null));
        alertAttributes.add(new ComponentAttribute("type", null, null, null));
        alertAttributes.add(new ComponentAttribute("description", null, null, null));
        alertAttributes.add(new ComponentAttribute("closable", null, null, null));
        alertAttributes.add(new ComponentAttribute("show-icon", null, null, null));
        alertAttributes.add(new ComponentAttribute("center", null, null, null));
        alertAttributes.add(new ComponentAttribute("close-text", null, null, null));
        alertAttributes.add(new ComponentAttribute("closeable", null, null, null));
        alertAttributes.add(new ComponentAttribute("effect", null, null, null));

        List<ComponentEvent> alertEvents = new ArrayList<>();
        alertEvents.add(new ComponentEvent("close", null, null));

        addComponent("el-alert", "提示", "<el-alert title=\"成功提示\" type=\"success\"/>", alertAttributes, alertEvents);

// el-dialog 对话框
        List<ComponentAttribute> dialogAttributes = new ArrayList<>();
        dialogAttributes.add(new ComponentAttribute("title", null, null, null));
        dialogAttributes.add(new ComponentAttribute("v-model", null, null, null));
        dialogAttributes.add(new ComponentAttribute("width", null, null, null));
        dialogAttributes.add(new ComponentAttribute("top", null, null, null));
        dialogAttributes.add(new ComponentAttribute("modal", null, null, null));
        dialogAttributes.add(new ComponentAttribute("modal-append-to-body", null, null, null));
        dialogAttributes.add(new ComponentAttribute("append-to-body", null, null, null));
        dialogAttributes.add(new ComponentAttribute("lock-scroll", null, null, null));
        dialogAttributes.add(new ComponentAttribute("close-on-click-modal", null, null, null));
        dialogAttributes.add(new ComponentAttribute("close-on-press-escape", null, null, null));
        dialogAttributes.add(new ComponentAttribute("show-close", null, null, null));
        dialogAttributes.add(new ComponentAttribute("destroy-on-close", null, null, null));
        dialogAttributes.add(new ComponentAttribute("center", null, null, null));
        dialogAttributes.add(new ComponentAttribute("align-center", null, null, null));
        dialogAttributes.add(new ComponentAttribute("fullscreen", null, null, null));
        dialogAttributes.add(new ComponentAttribute("draggable", null, null, null));
        dialogAttributes.add(new ComponentAttribute("overflow", null, null, null));

        List<ComponentEvent> dialogEvents = new ArrayList<>();
        dialogEvents.add(new ComponentEvent("open", null, null));
        dialogEvents.add(new ComponentEvent("close", null, null));
        dialogEvents.add(new ComponentEvent("closed", null, null));
        dialogEvents.add(new ComponentEvent("update:visible", null, null));

        addComponent("el-dialog", "对话框", "<el-dialog title=\"标题\" v-model=\"dialogVisible\">\n  内容区域\n</el-dialog>", dialogAttributes, dialogEvents);

// el-drawer 抽屉
        List<ComponentAttribute> drawerAttributes = new ArrayList<>();
        drawerAttributes.add(new ComponentAttribute("title", null, null, null));
        drawerAttributes.add(new ComponentAttribute("v-model", null, null, null));
        drawerAttributes.add(new ComponentAttribute("direction", null, null, null));
        drawerAttributes.add(new ComponentAttribute("size", null, null, null));
        drawerAttributes.add(new ComponentAttribute("with-header", null, null, null));
        drawerAttributes.add(new ComponentAttribute("modal", null, null, null));
        drawerAttributes.add(new ComponentAttribute("modal-append-to-body", null, null, null));
        drawerAttributes.add(new ComponentAttribute("append-to-body", null, null, null));
        drawerAttributes.add(new ComponentAttribute("lock-scroll", null, null, null));
        drawerAttributes.add(new ComponentAttribute("close-on-click-modal", null, null, null));
        drawerAttributes.add(new ComponentAttribute("close-on-press-escape", null, null, null));
        drawerAttributes.add(new ComponentAttribute("show-close", null, null, null));
        drawerAttributes.add(new ComponentAttribute("destroy-on-close", null, null, null));
        drawerAttributes.add(new ComponentAttribute("wrapperClosable", null, null, null));
        drawerAttributes.add(new ComponentAttribute("z-index", null, null, null));

        List<ComponentEvent> drawerEvents = new ArrayList<>();
        drawerEvents.add(new ComponentEvent("open", null, null));
        drawerEvents.add(new ComponentEvent("close", null, null));
        drawerEvents.add(new ComponentEvent("closed", null, null));
        drawerEvents.add(new ComponentEvent("update:modelValue", null, null));

        addComponent("el-drawer", "抽屉", "<el-drawer title=\"标题\" v-model=\"drawer\">\n  内容区域\n</el-drawer>", drawerAttributes, drawerEvents);

// el-form 表单
        List<ComponentAttribute> formAttributes = new ArrayList<>();
        formAttributes.add(new ComponentAttribute("model", null, null, null));
        formAttributes.add(new ComponentAttribute("rules", null, null, null));
        formAttributes.add(new ComponentAttribute("label-position", null, null, null));
        formAttributes.add(new ComponentAttribute("label-width", null, null, null));
        formAttributes.add(new ComponentAttribute("label-suffix", null, null, null));
        formAttributes.add(new ComponentAttribute("hide-required-asterisk", null, null, null));
        formAttributes.add(new ComponentAttribute("show-message", null, null, null));
        formAttributes.add(new ComponentAttribute("inline-message", null, null, null));
        formAttributes.add(new ComponentAttribute("status-icon", null, null, null));
        formAttributes.add(new ComponentAttribute("validate-on-rule-change", null, null, null));
        formAttributes.add(new ComponentAttribute("size", null, null, null));
        formAttributes.add(new ComponentAttribute("disabled", null, null, null));
        formAttributes.add(new ComponentAttribute("scroll-to-error", null, null, null));
        formAttributes.add(new ComponentAttribute("scroll-into-view", null, null, null));

        List<ComponentEvent> formEvents = new ArrayList<>();
        formEvents.add(new ComponentEvent("validate", null, null));
        formEvents.add(new ComponentEvent("validate-field", null, null));
        formEvents.add(new ComponentEvent("clear-validate", null, null));
        formEvents.add(new ComponentEvent("reset-fields", null, null));

        addComponent("el-form", "表单", "<el-form :model=\"form\" :rules=\"rules\">\n  <el-form-item label=\"名称\" prop=\"name\">\n    <el-input v-model=\"form.name\"/>\n  </el-form-item>\n</el-form>", formAttributes, formEvents);

// el-form-item 表单项
        List<ComponentAttribute> formItemAttributes = new ArrayList<>();
        formItemAttributes.add(new ComponentAttribute("label", null, null, null));
        formItemAttributes.add(new ComponentAttribute("prop", null, null, null));
        formItemAttributes.add(new ComponentAttribute("rules", null, null, null));
        formItemAttributes.add(new ComponentAttribute("error", null, null, null));
        formItemAttributes.add(new ComponentAttribute("required", null, null, null));
        formItemAttributes.add(new ComponentAttribute("inline-message", null, null, null));
        formItemAttributes.add(new ComponentAttribute("show-message", null, null, null));
        formItemAttributes.add(new ComponentAttribute("size", null, null, null));
        formItemAttributes.add(new ComponentAttribute("style", null, null, null));
        formItemAttributes.add(new ComponentAttribute("class", null, null, null));

        List<ComponentEvent> formItemEvents = new ArrayList<>();
        formItemEvents.add(new ComponentEvent("validate", null, null));

        addComponent("el-form-item", "表单项", "<el-form-item label=\"名称\" prop=\"name\">\n  <el-input v-model=\"form.name\"/>\n</el-form-item>", formItemAttributes, formItemEvents);

// el-switch 开关
        List<ComponentAttribute> switchAttributes = new ArrayList<>();
        switchAttributes.add(new ComponentAttribute("v-model", null, null, null));
        switchAttributes.add(new ComponentAttribute("disabled", null, null, null));
        switchAttributes.add(new ComponentAttribute("loading", null, null, null));
        switchAttributes.add(new ComponentAttribute("width", null, null, null));
        switchAttributes.add(new ComponentAttribute("inline-prompt", null, null, null));
        switchAttributes.add(new ComponentAttribute("active-icon", null, null, null));
        switchAttributes.add(new ComponentAttribute("inactive-icon", null, null, null));
        switchAttributes.add(new ComponentAttribute("active-color", null, null, null));
        switchAttributes.add(new ComponentAttribute("inactive-color", null, null, null));
        switchAttributes.add(new ComponentAttribute("active-text", null, null, null));
        switchAttributes.add(new ComponentAttribute("inactive-text", null, null, null));
        switchAttributes.add(new ComponentAttribute("active-value", null, null, null));
        switchAttributes.add(new ComponentAttribute("inactive-value", null, null, null));
        switchAttributes.add(new ComponentAttribute("name", null, null, null));
        switchAttributes.add(new ComponentAttribute("validate-event", null, null, null));

        List<ComponentEvent> switchEvents = new ArrayList<>();
        switchEvents.add(new ComponentEvent("change", null, null));
        switchEvents.add(new ComponentEvent("update:modelValue", null, null));

        addComponent("el-switch", "开关", "<el-switch v-model=\"value\"/>", switchAttributes, switchEvents);

// el-slider 滑块
        List<ComponentAttribute> sliderAttributes = new ArrayList<>();
        sliderAttributes.add(new ComponentAttribute("v-model", null, null, null));
        sliderAttributes.add(new ComponentAttribute("min", null, null, null));
        sliderAttributes.add(new ComponentAttribute("max", null, null, null));
        sliderAttributes.add(new ComponentAttribute("step", null, null, null));
        sliderAttributes.add(new ComponentAttribute("show-input", null, null, null));
        sliderAttributes.add(new ComponentAttribute("show-input-controls", null, null, null));
        sliderAttributes.add(new ComponentAttribute("input-size", null, null, null));
        sliderAttributes.add(new ComponentAttribute("show-stops", null, null, null));
        sliderAttributes.add(new ComponentAttribute("show-tooltip", null, null, null));
        sliderAttributes.add(new ComponentAttribute("format-tooltip", null, null, null));
        sliderAttributes.add(new ComponentAttribute("range", null, null, null));
        sliderAttributes.add(new ComponentAttribute("vertical", null, null, null));
        sliderAttributes.add(new ComponentAttribute("height", null, null, null));
        sliderAttributes.add(new ComponentAttribute("label", null, null, null));
        sliderAttributes.add(new ComponentAttribute("debounce", null, null, null));
        sliderAttributes.add(new ComponentAttribute("tooltip-class", null, null, null));
        sliderAttributes.add(new ComponentAttribute("marks", null, null, null));

        List<ComponentEvent> sliderEvents = new ArrayList<>();
        sliderEvents.add(new ComponentEvent("change", null, null));
        sliderEvents.add(new ComponentEvent("input", null, null));
        sliderEvents.add(new ComponentEvent("update:modelValue", null, null));

        addComponent("el-slider", "滑块", "<el-slider v-model=\"value\"/>", sliderAttributes, sliderEvents);

// el-time-picker 时间选择器
        List<ComponentAttribute> timePickerAttributes = new ArrayList<>();
        timePickerAttributes.add(new ComponentAttribute("v-model", null, null, null));
        timePickerAttributes.add(new ComponentAttribute("placeholder", null, null, null));
        timePickerAttributes.add(new ComponentAttribute("disabled", null, null, null));
        timePickerAttributes.add(new ComponentAttribute("editable", null, null, null));
        timePickerAttributes.add(new ComponentAttribute("clearable", null, null, null));
        timePickerAttributes.add(new ComponentAttribute("size", null, null, null));
        timePickerAttributes.add(new ComponentAttribute("format", null, null, null));
        timePickerAttributes.add(new ComponentAttribute("value-format", null, null, null));
        timePickerAttributes.add(new ComponentAttribute("default-value", null, null, null));
        timePickerAttributes.add(new ComponentAttribute("prefix-icon", null, null, null));
        timePickerAttributes.add(new ComponentAttribute("clear-icon", null, null, null));
        timePickerAttributes.add(new ComponentAttribute("is-range", null, null, null));
        timePickerAttributes.add(new ComponentAttribute("arrow-control", null, null, null));
        timePickerAttributes.add(new ComponentAttribute("align", null, null, null));
        timePickerAttributes.add(new ComponentAttribute("popper-class", null, null, null));
        timePickerAttributes.add(new ComponentAttribute("range-separator", null, null, null));
        timePickerAttributes.add(new ComponentAttribute("default-start-time", null, null, null));
        timePickerAttributes.add(new ComponentAttribute("default-end-time", null, null, null));

        List<ComponentEvent> timePickerEvents = new ArrayList<>();
        timePickerEvents.add(new ComponentEvent("change", null, null));
        timePickerEvents.add(new ComponentEvent("blur", null, null));
        timePickerEvents.add(new ComponentEvent("focus", null, null));
        timePickerEvents.add(new ComponentEvent("update:modelValue", null, null));

        addComponent("el-time-picker", "时间选择器", "<el-time-picker v-model=\"value\" placeholder=\"选择时间\"/>", timePickerAttributes, timePickerEvents);

// el-date-picker 日期选择器
        List<ComponentAttribute> datePickerAttributes = new ArrayList<>();
        datePickerAttributes.add(new ComponentAttribute("v-model", null, null, null));
        datePickerAttributes.add(new ComponentAttribute("type", null, null, null));
        datePickerAttributes.add(new ComponentAttribute("placeholder", null, null, null));
        datePickerAttributes.add(new ComponentAttribute("disabled", null, null, null));
        datePickerAttributes.add(new ComponentAttribute("clearable", null, null, null));
        datePickerAttributes.add(new ComponentAttribute("size", null, null, null));
        datePickerAttributes.add(new ComponentAttribute("format", null, null, null));
        datePickerAttributes.add(new ComponentAttribute("value-format", null, null, null));
        datePickerAttributes.add(new ComponentAttribute("date-format", null, null, null));
        datePickerAttributes.add(new ComponentAttribute("prepend", null, null, null));
        datePickerAttributes.add(new ComponentAttribute("append", null, null, null));
        datePickerAttributes.add(new ComponentAttribute("start-placeholder", null, null, null));
        datePickerAttributes.add(new ComponentAttribute("end-placeholder", null, null, null));
        datePickerAttributes.add(new ComponentAttribute("default-value", null, null, null));
        datePickerAttributes.add(new ComponentAttribute("default-time", null, null, null));
        datePickerAttributes.add(new ComponentAttribute("unlink-panels", null, null, null));
        datePickerAttributes.add(new ComponentAttribute("prefix-icon", null, null, null));
        datePickerAttributes.add(new ComponentAttribute("clear-icon", null, null, null));
        datePickerAttributes.add(new ComponentAttribute("shortcuts", null, null, null));
        datePickerAttributes.add(new ComponentAttribute("disabled-date", null, null, null));
        datePickerAttributes.add(new ComponentAttribute("cell-class-name", null, null, null));
        datePickerAttributes.add(new ComponentAttribute("calendars", null, null, null));

        List<ComponentEvent> datePickerEvents = new ArrayList<>();
        datePickerEvents.add(new ComponentEvent("change", null, null));
        datePickerEvents.add(new ComponentEvent("blur", null, null));
        datePickerEvents.add(new ComponentEvent("focus", null, null));
        datePickerEvents.add(new ComponentEvent("update:modelValue", null, null));
        datePickerEvents.add(new ComponentEvent("panel-change", null, null));

        addComponent("el-date-picker", "日期选择器", "<el-date-picker v-model=\"value\" type=\"date\" placeholder=\"选择日期\"/>", datePickerAttributes, datePickerEvents);

// el-cascader 级联选择器
        List<ComponentAttribute> cascaderAttributes = new ArrayList<>();
        cascaderAttributes.add(new ComponentAttribute("v-model", null, null, null));
        cascaderAttributes.add(new ComponentAttribute("options", null, null, null));
        cascaderAttributes.add(new ComponentAttribute("props", null, null, null));
        cascaderAttributes.add(new ComponentAttribute("size", null, null, null));
        cascaderAttributes.add(new ComponentAttribute("placeholder", null, null, null));
        cascaderAttributes.add(new ComponentAttribute("disabled", null, null, null));
        cascaderAttributes.add(new ComponentAttribute("clearable", null, null, null));
        cascaderAttributes.add(new ComponentAttribute("filterable", null, null, null));
        cascaderAttributes.add(new ComponentAttribute("filter-method", null, null, null));
        cascaderAttributes.add(new ComponentAttribute("debounce", null, null, null));
        cascaderAttributes.add(new ComponentAttribute("before-filter", null, null, null));
        cascaderAttributes.add(new ComponentAttribute("popper-class", null, null, null));
        cascaderAttributes.add(new ComponentAttribute("popper-append-to-body", null, null, null));
        cascaderAttributes.add(new ComponentAttribute("expand-trigger", null, null, null));
        cascaderAttributes.add(new ComponentAttribute("show-all-levels", null, null, null));
        cascaderAttributes.add(new ComponentAttribute("check-strictly", null, null, null));
        cascaderAttributes.add(new ComponentAttribute("emit-path", null, null, null));
        cascaderAttributes.add(new ComponentAttribute("filter", null, null, null));
        cascaderAttributes.add(new ComponentAttribute("manual", null, null, null));
        cascaderAttributes.add(new ComponentAttribute("menu-class", null, null, null));
        cascaderAttributes.add(new ComponentAttribute("max-collapse-ensure", null, null, null));

        List<ComponentEvent> cascaderEvents = new ArrayList<>();
        cascaderEvents.add(new ComponentEvent("change", null, null));
        cascaderEvents.add(new ComponentEvent("expand-change", null, null));
        cascaderEvents.add(new ComponentEvent("blur", null, null));
        cascaderEvents.add(new ComponentEvent("focus", null, null));
        cascaderEvents.add(new ComponentEvent("visible-change", null, null));

        addComponent("el-cascader", "级联选择器", "<el-cascader v-model=\"value\" :options=\"options\"/>", cascaderAttributes, cascaderEvents);

// el-upload 上传
        List<ComponentAttribute> uploadAttributes = new ArrayList<>();
        uploadAttributes.add(new ComponentAttribute("action", null, null, null));
        uploadAttributes.add(new ComponentAttribute("headers", null, null, null));
        uploadAttributes.add(new ComponentAttribute("method", null, null, null));
        uploadAttributes.add(new ComponentAttribute("multiple", null, null, null));
        uploadAttributes.add(new ComponentAttribute("data", null, null, null));
        uploadAttributes.add(new ComponentAttribute("name", null, null, null));
        uploadAttributes.add(new ComponentAttribute("with-credentials", null, null, null));
        uploadAttributes.add(new ComponentAttribute("show-file-list", null, null, null));
        uploadAttributes.add(new ComponentAttribute("drag", null, null, null));
        uploadAttributes.add(new ComponentAttribute("accept", null, null, null));
        uploadAttributes.add(new ComponentAttribute("auto-upload", null, null, null));
        uploadAttributes.add(new ComponentAttribute("limit", null, null, null));
        uploadAttributes.add(new ComponentAttribute("http-request", null, null, null));
        uploadAttributes.add(new ComponentAttribute("disabled", null, null, null));
        uploadAttributes.add(new ComponentAttribute("list-type", null, null, null));
        uploadAttributes.add(new ComponentAttribute("file-list", null, null, null));
        uploadAttributes.add(new ComponentAttribute("upload-raw", null, null, null));

        List<ComponentEvent> uploadEvents = new ArrayList<>();
        uploadEvents.add(new ComponentEvent("change", null, null));
        uploadEvents.add(new ComponentEvent("success", null, null));
        uploadEvents.add(new ComponentEvent("error", null, null));
        uploadEvents.add(new ComponentEvent("progress", null, null));
        uploadEvents.add(new ComponentEvent("exceed", null, null));
        uploadEvents.add(new ComponentEvent("preview", null, null));
        uploadEvents.add(new ComponentEvent("remove", null, null));
        uploadEvents.add(new ComponentEvent("update:file-list", null, null));

        addComponent("el-upload", "上传", "<el-upload action=\"/upload\" :auto-upload=\"false\">\n  <el-button>点击上传</el-button>\n</el-upload>", uploadAttributes, uploadEvents);

// el-container 布局容器
        List<ComponentAttribute> containerAttributes = new ArrayList<>();
        containerAttributes.add(new ComponentAttribute("direction", null, null, null));

        addComponent("el-container", "布局容器", "<el-container>\n  <el-header></el-header>\n  <el-container>\n    <el-aside></el-aside>\n    <el-main></el-main>\n  </el-container>\n  <el-footer></el-footer>\n</el-container>", containerAttributes, new ArrayList<>());

// el-header 顶部
        List<ComponentAttribute> headerAttributes = new ArrayList<>();
        headerAttributes.add(new ComponentAttribute("height", null, null, null));

        addComponent("el-header", "顶部", "<el-header>顶部内容</el-header>", headerAttributes, new ArrayList<>());

// el-aside 侧边栏
        List<ComponentAttribute> asideAttributes = new ArrayList<>();
        asideAttributes.add(new ComponentAttribute("width", null, null, null));

        addComponent("el-aside", "侧边栏", "<el-aside width=\"200px\">侧边栏内容</el-aside>", asideAttributes, new ArrayList<>());

// el-main 主要内容
        addComponent("el-main", "主要内容", "<el-main>主体内容</el-main>", new ArrayList<>(), new ArrayList<>());

// el-footer 底部
        List<ComponentAttribute> footerAttributes = new ArrayList<>();
        footerAttributes.add(new ComponentAttribute("height", null, null, null));

        addComponent("el-footer", "底部", "<el-footer>底部内容</el-footer>", footerAttributes, new ArrayList<>());

// el-row 行
        List<ComponentAttribute> rowAttributes = new ArrayList<>();
        rowAttributes.add(new ComponentAttribute("gutter", null, null, null));
        rowAttributes.add(new ComponentAttribute("type", null, null, null));
        rowAttributes.add(new ComponentAttribute("justify", null, null, null));
        rowAttributes.add(new ComponentAttribute("align", null, null, null));
        rowAttributes.add(new ComponentAttribute("tag", null, null, null));

        List<ComponentEvent> rowEvents = new ArrayList<>();
        rowEvents.add(new ComponentEvent("click", null, null));

        addComponent("el-row", "行", "<el-row :gutter=\"20\">\n  <el-col :span=\"12\"></el-col>\n</el-row>", rowAttributes, rowEvents);

// el-col 列
        List<ComponentAttribute> colAttributes = new ArrayList<>();
        colAttributes.add(new ComponentAttribute("span", null, null, null));
        colAttributes.add(new ComponentAttribute("offset", null, null, null));
        colAttributes.add(new ComponentAttribute("push", null, null, null));
        colAttributes.add(new ComponentAttribute("pull", null, null, null));
        colAttributes.add(new ComponentAttribute("xs", null, null, null));
        colAttributes.add(new ComponentAttribute("sm", null, null, null));
        colAttributes.add(new ComponentAttribute("md", null, null, null));
        colAttributes.add(new ComponentAttribute("lg", null, null, null));
        colAttributes.add(new ComponentAttribute("xl", null, null, null));
        colAttributes.add(new ComponentAttribute("tag", null, null, null));

        List<ComponentEvent> colEvents = new ArrayList<>();
        colEvents.add(new ComponentEvent("click", null, null));

        addComponent("el-col", "列", "<el-col :span=\"12\"><div></div></el-col>", colAttributes, colEvents);

// el-icon 图标
        addComponent("el-icon", "图标", "<el-icon><图标名/></el-icon>", new ArrayList<>(), new ArrayList<>());

// el-avatar 头像
        List<ComponentAttribute> avatarAttributes = new ArrayList<>();
        avatarAttributes.add(new ComponentAttribute("size", null, null, null));
        avatarAttributes.add(new ComponentAttribute("src", null, null, null));
        avatarAttributes.add(new ComponentAttribute("src-set", null, null, null));
        avatarAttributes.add(new ComponentAttribute("alt", null, null, null));
        avatarAttributes.add(new ComponentAttribute("fit", null, null, null));
        avatarAttributes.add(new ComponentAttribute("icon", null, null, null));
        avatarAttributes.add(new ComponentAttribute("loading", null, null, null));
        avatarAttributes.add(new ComponentAttribute("error", null, null, null));

        List<ComponentEvent> avatarEvents = new ArrayList<>();
        avatarEvents.add(new ComponentEvent("error", null, null));

        addComponent("el-avatar", "头像", "<el-avatar :size=\"60\">User</el-avatar>", avatarAttributes, avatarEvents);

// el-dropdown 下拉菜单
        List<ComponentAttribute> dropdownAttributes = new ArrayList<>();
        dropdownAttributes.add(new ComponentAttribute("type", null, null, null));
        dropdownAttributes.add(new ComponentAttribute("trigger", null, null, null));
        dropdownAttributes.add(new ComponentAttribute("size", null, null, null));
        dropdownAttributes.add(new ComponentAttribute("max-height", null, null, null));
        dropdownAttributes.add(new ComponentAttribute("hide-on-click", null, null, null));
        dropdownAttributes.add(new ComponentAttribute("trigger-on-click", null, null, null));
        dropdownAttributes.add(new ComponentAttribute("router", null, null, null));
        dropdownAttributes.add(new ComponentAttribute("replace", null, null, null));
        dropdownAttributes.add(new ComponentAttribute("split-button", null, null, null));
        dropdownAttributes.add(new ComponentAttribute("hide-timeout", null, null, null));
        dropdownAttributes.add(new ComponentAttribute("show-timeout", null, null, null));
        dropdownAttributes.add(new ComponentAttribute("tabindex", null, null, null));

        List<ComponentEvent> dropdownEvents = new ArrayList<>();
        dropdownEvents.add(new ComponentEvent("click", null, null));
        dropdownEvents.add(new ComponentEvent("command", null, null));
        dropdownEvents.add(new ComponentEvent("visible-change", null, null));

        addComponent("el-dropdown", "下拉菜单", "<el-dropdown>\n  <span>菜单</span>\n  <template #dropdown>\n    <el-dropdown-menu>\n      <el-dropdown-item>操作1</el-dropdown-item>\n    </el-dropdown-menu>\n  </template>\n</el-dropdown>", dropdownAttributes, dropdownEvents);

// el-dropdown-menu 下拉菜单项容器
        addComponent("el-dropdown-menu", "下拉菜单项容器", "<el-dropdown-menu>\n  <el-dropdown-item>操作</el-dropdown-item>\n</el-dropdown-menu>", new ArrayList<>(), new ArrayList<>());

// el-dropdown-item 菜单项
        List<ComponentAttribute> dropdownItemAttributes = new ArrayList<>();
        dropdownItemAttributes.add(new ComponentAttribute("command", null, null, null));
        dropdownItemAttributes.add(new ComponentAttribute("disabled", null, null, null));
        dropdownItemAttributes.add(new ComponentAttribute("divided", null, null, null));
        dropdownItemAttributes.add(new ComponentAttribute("icon", null, null, null));

        List<ComponentEvent> dropdownItemEvents = new ArrayList<>();
        dropdownItemEvents.add(new ComponentEvent("click", null, null));

        addComponent("el-dropdown-item", "菜单项", "<el-dropdown-item>操作</el-dropdown-item>", dropdownItemAttributes, dropdownItemEvents);

// el-card 卡片
        List<ComponentAttribute> cardAttributes = new ArrayList<>();
        cardAttributes.add(new ComponentAttribute("body-style", null, null, null));
        cardAttributes.add(new ComponentAttribute("shadow", null, null, null));
        cardAttributes.add(new ComponentAttribute("header", null, null, null));

        List<ComponentEvent> cardEvents = new ArrayList<>();
        cardEvents.add(new ComponentEvent("click", null, null));

        addComponent("el-card", "卡片", "<el-card>\n  <div>卡片内容</div>\n</el-card>", cardAttributes, cardEvents);

// el-timeline 时间线
        addComponent("el-timeline", "时间线", "<el-timeline>\n  <el-timeline-item timestamp=\"2024-01-01\">内容</el-timeline-item>\n</el-timeline>", new ArrayList<>(), new ArrayList<>());

// el-timeline-item 时间线项
        List<ComponentAttribute> timelineItemAttributes = new ArrayList<>();
        timelineItemAttributes.add(new ComponentAttribute("timestamp", null, null, null));
        timelineItemAttributes.add(new ComponentAttribute("placement", null, null, null));
        timelineItemAttributes.add(new ComponentAttribute("type", null, null, null));
        timelineItemAttributes.add(new ComponentAttribute("color", null, null, null));
        timelineItemAttributes.add(new ComponentAttribute("hollow", null, null, null));
        timelineItemAttributes.add(new ComponentAttribute("size", null, null, null));
        timelineItemAttributes.add(new ComponentAttribute("icon", null, null, null));
        timelineItemAttributes.add(new ComponentAttribute("fix-utc-offset", null, null, null));

        List<ComponentEvent> timelineItemEvents = new ArrayList<>();
        timelineItemEvents.add(new ComponentEvent("click", null, null));

        addComponent("el-timeline-item", "时间线项", "<el-timeline-item timestamp=\"时间\" placement=\"top\">内容</el-timeline-item>", timelineItemAttributes, timelineItemEvents);

// el-empty 空状态
        List<ComponentAttribute> emptyAttributes = new ArrayList<>();
        emptyAttributes.add(new ComponentAttribute("image", null, null, null));
        emptyAttributes.add(new ComponentAttribute("description", null, null, null));
        emptyAttributes.add(new ComponentAttribute("image-size", null, null, null));

        List<ComponentEvent> emptyEvents = new ArrayList<>();
        emptyEvents.add(new ComponentEvent("click", null, null));

        addComponent("el-empty", "空状态", "<el-empty description=\"暂无数据\"/>", emptyAttributes, emptyEvents);

// el-divider 分割线
        List<ComponentAttribute> dividerAttributes = new ArrayList<>();
        dividerAttributes.add(new ComponentAttribute("direction", null, null, null));
        dividerAttributes.add(new ComponentAttribute("content-position", null, null, null));
        dividerAttributes.add(new ComponentAttribute("border-style", null, null, null));
        dividerAttributes.add(new ComponentAttribute("class-style", null, null, null));

        List<ComponentEvent> dividerEvents = new ArrayList<>();
        dividerEvents.add(new ComponentEvent("click", null, null));

        addComponent("el-divider", "分割线", "<el-divider>文字</el-divider>", dividerAttributes, dividerEvents);

// el-skeleton 骨架屏
        List<ComponentAttribute> skeletonAttributes = new ArrayList<>();
        skeletonAttributes.add(new ComponentAttribute("animated", null, null, null));
        skeletonAttributes.add(new ComponentAttribute("rows", null, null, null));
        skeletonAttributes.add(new ComponentAttribute("rows-width", null, null, null));
        skeletonAttributes.add(new ComponentAttribute("rows-height", null, null, null));
        skeletonAttributes.add(new ComponentAttribute("throttle", null, null, null));
        skeletonAttributes.add(new ComponentAttribute("loading", null, null, null));
        skeletonAttributes.add(new ComponentAttribute("template", null, null, null));

        addComponent("el-skeleton", "骨架屏", "<el-skeleton :rows=\"3\"/>", skeletonAttributes, new ArrayList<>());

// el-skeleton-item 骨架屏项
        List<ComponentAttribute> skeletonItemAttributes = new ArrayList<>();
        skeletonItemAttributes.add(new ComponentAttribute("variant", null, null, null));

        addComponent("el-skeleton-item", "骨架屏项", "<el-skeleton-item variant=\"image\"/>", skeletonItemAttributes, new ArrayList<>());

// el-result 结果页
        List<ComponentAttribute> resultAttributes = new ArrayList<>();
        resultAttributes.add(new ComponentAttribute("icon", null, null, null));
        resultAttributes.add(new ComponentAttribute("title", null, null, null));
        resultAttributes.add(new ComponentAttribute("sub-title", null, null, null));

        List<ComponentEvent> resultEvents = new ArrayList<>();
        resultEvents.add(new ComponentEvent("click", null, null));

        addComponent("el-result", "结果页", "<el-result icon=\"success\" title=\"title\" sub-title=\"sub-title\">\n  <template #extra>\n    <el-button type=\"primary\">返回</el-button>\n  </template>\n</el-result>", resultAttributes, resultEvents);

// el-statistic 统计
        List<ComponentAttribute> statisticAttributes = new ArrayList<>();
        statisticAttributes.add(new ComponentAttribute("title", null, null, null));
        statisticAttributes.add(new ComponentAttribute("value", null, null, null));
        statisticAttributes.add(new ComponentAttribute("precision", null, null, null));
        statisticAttributes.add(new ComponentAttribute("prefix", null, null, null));
        statisticAttributes.add(new ComponentAttribute("suffix", null, null, null));
        statisticAttributes.add(new ComponentAttribute("decimal-separator", null, null, null));
        statisticAttributes.add(new ComponentAttribute("group-separator", null, null, null));
        statisticAttributes.add(new ComponentAttribute("loading", null, null, null));
        statisticAttributes.add(new ComponentAttribute("count-up", null, null, null));
        statisticAttributes.add(new ComponentAttribute("count-up-duration", null, null, null));
        statisticAttributes.add(new ComponentAttribute("count-up-start-val", null, null, null));
        statisticAttributes.add(new ComponentAttribute("count-up-decimal", null, null, null));
        statisticAttributes.add(new ComponentAttribute("count-up-decimals", null, null, null));
        statisticAttributes.add(new ComponentAttribute("count-up-options", null, null, null));

        List<ComponentEvent> statisticEvents = new ArrayList<>();
        statisticEvents.add(new ComponentEvent("click", null, null));

        addComponent("el-statistic", "统计", "<el-statistic title=\"总销售额\" :value=\"1000\"/>", statisticAttributes, statisticEvents);

// el-descriptions 描述列表
        List<ComponentAttribute> descriptionsAttributes = new ArrayList<>();
        descriptionsAttributes.add(new ComponentAttribute("column", null, null, null));
        descriptionsAttributes.add(new ComponentAttribute("border", null, null, null));
        descriptionsAttributes.add(new ComponentAttribute("direction", null, null, null));
        descriptionsAttributes.add(new ComponentAttribute("size", null, null, null));
        descriptionsAttributes.add(new ComponentAttribute("title", null, null, null));
        descriptionsAttributes.add(new ComponentAttribute("extra", null, null, null));
        descriptionsAttributes.add(new ComponentAttribute("column-spacing", null, null, null));
        descriptionsAttributes.add(new ComponentAttribute("label-width", null, null, null));
        descriptionsAttributes.add(new ComponentAttribute("label-class-name", null, null, null));
        descriptionsAttributes.add(new ComponentAttribute("content-class-name", null, null, null));
        descriptionsAttributes.add(new ComponentAttribute("colon", null, null, null));
        descriptionsAttributes.add(new ComponentAttribute("loading", null, null, null));

        List<ComponentEvent> descriptionsEvents = new ArrayList<>();
        descriptionsEvents.add(new ComponentEvent("click", null, null));

        addComponent("el-descriptions", "描述列表", "<el-descriptions title=\"用户信息\" :column=\"2\" border>\n  <el-descriptions-item label=\"用户名\">kooriookami</el-descriptions-item>\n</el-descriptions>", descriptionsAttributes, descriptionsEvents);

// el-descriptions-item 描述项
        List<ComponentAttribute> descriptionsItemAttributes = new ArrayList<>();
        descriptionsItemAttributes.add(new ComponentAttribute("label", null, null, null));
        descriptionsItemAttributes.add(new ComponentAttribute("span", null, null, null));
        descriptionsItemAttributes.add(new ComponentAttribute("width", null, null, null));
        descriptionsItemAttributes.add(new ComponentAttribute("min-width", null, null, null));
        descriptionsItemAttributes.add(new ComponentAttribute("align", null, null, null));
        descriptionsItemAttributes.add(new ComponentAttribute("label-align", null, null, null));
        descriptionsItemAttributes.add(new ComponentAttribute("class-name", null, null, null));
        descriptionsItemAttributes.add(new ComponentAttribute("content-class-name", null, null, null));

        addComponent("el-descriptions-item", "描述项", "<el-descriptions-item label=\"用户名\">kooriookami</el-descriptions-item>", descriptionsItemAttributes, new ArrayList<>());

// el-calendar 日历
        List<ComponentAttribute> calendarAttributes = new ArrayList<>();
        calendarAttributes.add(new ComponentAttribute("v-model", null, null, null));
        calendarAttributes.add(new ComponentAttribute("range", null, null, null));
        calendarAttributes.add(new ComponentAttribute("first-day-of-week", null, null, null));
        calendarAttributes.add(new ComponentAttribute("disabled-date", null, null, null));

        List<ComponentEvent> calendarEvents = new ArrayList<>();
        calendarEvents.add(new ComponentEvent("date-change", null, null));

        addComponent("el-calendar", "日历", "<el-calendar v-model=\"value\"/>", calendarAttributes, calendarEvents);

// el-backtop 回到顶部
        List<ComponentAttribute> backtopAttributes = new ArrayList<>();
        backtopAttributes.add(new ComponentAttribute("target", null, null, null));
        backtopAttributes.add(new ComponentAttribute("visibility-height", null, null, null));
        backtopAttributes.add(new ComponentAttribute("right", null, null, null));
        backtopAttributes.add(new ComponentAttribute("bottom", null, null, null));
        backtopAttributes.add(new ComponentAttribute("on-click", null, null, null));
        backtopAttributes.add(new ComponentAttribute("smooth", null, null, null));

        List<ComponentEvent> backtopEvents = new ArrayList<>();
        backtopEvents.add(new ComponentEvent("click", null, null));

        addComponent("el-backtop", "回到顶部", "<el-backtop :right=\"100\" :bottom=\"100\"/>", backtopAttributes, backtopEvents);

// el-infinite-scroll 无限滚动
        List<ComponentAttribute> infiniteScrollAttributes = new ArrayList<>();
        infiniteScrollAttributes.add(new ComponentAttribute("v-infinite-scroll", null, null, null));
        infiniteScrollAttributes.add(new ComponentAttribute("disabled", null, null, null));
        infiniteScrollAttributes.add(new ComponentAttribute("distance", null, null, null));
        infiniteScrollAttributes.add(new ComponentAttribute("interval", null, null, null));
        infiniteScrollAttributes.add(new ComponentAttribute("immediate", null, null, null));

        addComponent("el-infinite-scroll", "无限滚动", "<div v-infinite-scroll=\"load\">内容</div>", infiniteScrollAttributes, new ArrayList<>());
    }

    private static void addComponent(String tag, String name, String template, List<ComponentAttribute> attrs, List<ComponentEvent> events) {
        COMPONENTS.put(tag, new ComponentInfo(tag, name, template, attrs, events));
    }

    private static void addComponent(String tag, String name, String template, List<ComponentAttribute> attrs) {
        COMPONENTS.put(tag, new ComponentInfo(tag, name, template, attrs, new ArrayList<>()));
    }

    private static void addComponent(String tag, String name, List<ComponentAttribute> attrs, List<ComponentEvent> events) {
        COMPONENTS.put(tag, new ComponentInfo(tag, name, "", attrs, events));
    }

    private static void addComponent(String tag, String name, String template) {
        COMPONENTS.put(tag, new ComponentInfo(tag, name, template, new ArrayList<>(), new ArrayList<>()));
    }

    public static class ComponentInfo {
        public String tag;
        public String name;
        public String template;
        public List<ComponentAttribute> attrs;
        public List<ComponentEvent> events;

//        public ComponentInfo(String tag, String name, String template, List<String> attrs, List<String> events) {
//            this.tag = tag;
//            this.name = name;
//            this.template = template;
//            this.attrs = attrs;
//            this.events = events;
//        }

        public ComponentInfo(String tag, String name, String template, List<ComponentAttribute> attrs, List<ComponentEvent> events) {
            this.tag = tag;
            this.name = name;
            this.attrs = attrs;
            this.events = events;
            this.template = template;
        }
    }

    public static class ComponentAttribute {
        public String name;
        public String description;
        public String type;
        public String defaultValue;

        public ComponentAttribute(String name, String description, String type, String defaultValue) {
            this.name = name;
            this.description = description;
            this.type = type;
            this.defaultValue = defaultValue;
        }
    }

    public static class ComponentSlot {
        public String name;
        public String description;

        public ComponentSlot(String name, String description, String type) {
            this.name = name;
            this.description = description;
        }
    }

    public static class ComponentEvent {
        public String name;
        public String description;
        public String type;

        public ComponentEvent(String name, String description, String type) {
            this.name = name;
            this.description = description;
            this.type = type;
        }
    }
}
