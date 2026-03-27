package com.elementplus.completion;

import com.sun.xml.bind.v2.TODO;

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
        btnAttributes.add(new ComponentAttribute("autofocus", "原生autofocus属性", "boolean", "false"));
        btnAttributes.add(new ComponentAttribute("native-type", "原生type属性", "enum", "button"));
        btnAttributes.add(new ComponentAttribute("auto-insert-space", "两个中文字符之间自动插入空格", "boolean", "false"));
        btnAttributes.add(new ComponentAttribute("color", "自定义按钮颜色", "string", "-"));
        btnAttributes.add(new ComponentAttribute("dark", "dark 模式", "boolean", "false"));
        btnAttributes.add(new ComponentAttribute("tag", "自定义元素标签", "string/component", "button"));

        List<ComponentEvent> btnEvents = new ArrayList<>();
        btnEvents.add(new ComponentEvent("click", "点击", "Function"));
        btnEvents.add(new ComponentEvent("focus", "获得焦点", "Function"));
        btnEvents.add(new ComponentEvent("blur", "失去焦点", "Function"));


        List<ComponentSlot> btnSlots = new ArrayList<>();
        btnSlots.add(new ComponentSlot("default", "自定义默认内容"));
        btnSlots.add(new ComponentSlot("loading", "自定义加载中组件"));
        btnSlots.add(new ComponentSlot("icon", "自定义图标组件"));

        List<ComponentExpose> btnExposes = new ArrayList<>();
        btnExposes.add(new ComponentExpose("ref", "按钮html元素", "Ref<HTMLButtonElement>"));
        btnExposes.add(new ComponentExpose("size", "按钮尺寸", "ComputedRef<''|'small'|...>"));
        btnExposes.add(new ComponentExpose("type", "按钮类型", "ComputedRef<''|'default'|...>"));
        btnExposes.add(new ComponentExpose("disabled", "按钮已禁用", "ComputedRef<boolean>"));
        btnExposes.add(new ComponentExpose("shouldAddSpace", "是否在两个字符之间插入空格", "ComputedRef<boolean>"));

        addComponent("el-button", "按钮", "<el-button>按钮文字</el-button>", btnAttributes, btnEvents, btnSlots, new ArrayList<>(), btnExposes);

        List<ComponentAttribute> inputAttributes = new ArrayList<>();
        inputAttributes.add(new ComponentAttribute("type", "输入类型", "string", "text"));
        inputAttributes.add(new ComponentAttribute("model-value/v-model", "绑定值", "string/number", "-"));
        inputAttributes.add(new ComponentAttribute("model-modifiers", "v-model修饰符", "Object", "-"));
        inputAttributes.add(new ComponentAttribute("placeholder", "输入框占位文本", "string", "-"));
        inputAttributes.add(new ComponentAttribute("disabled", "是否禁用", "boolean", "false"));
        inputAttributes.add(new ComponentAttribute("clearable", "是否显示清除按钮，只有当type不是 textarea时生效", "boolean", "false"));
        inputAttributes.add(new ComponentAttribute("show-password", "是否显示切换密码图标", "boolean", "false"));
        inputAttributes.add(new ComponentAttribute("maxlength", "原生属性，最大输入长度", "string/number", "-"));
        inputAttributes.add(new ComponentAttribute("prefix-icon", "自定义前缀图标", "string/component", "-"));
        inputAttributes.add(new ComponentAttribute("suffix-icon", "自定义后缀图标", "string/component", "-"));


        inputAttributes.add(new ComponentAttribute("rows", "输入框行数，仅type为'textarea'时有效", "number", "-"));
        inputAttributes.add(new ComponentAttribute("autosize", "textarea 高度是否自适应，仅type为'textarea'时生效。可以接受一个对象，比如: { minRows: 2, maxRows: 6 }", "boolean/onject", "-"));
        inputAttributes.add(new ComponentAttribute("autocomplete", "原生autocomplete属性", "string", "off"));
        inputAttributes.add(new ComponentAttribute("name", "等价于原生input name属性", "string", "-"));
        inputAttributes.add(new ComponentAttribute("readonly", "原生readonly属性，是否只读", "boolean", "false"));
        inputAttributes.add(new ComponentAttribute("max", "原生max属性，设置最大值", "-", ""));
        inputAttributes.add(new ComponentAttribute("min", "原生min属性，设置最小值", "-", ""));
        inputAttributes.add(new ComponentAttribute("step", "原生属性，设置输入字段的合法数字间隔", ":::", "-"));
        inputAttributes.add(new ComponentAttribute("resize", "控制是否能被用户缩放", "enum", "-"));
        inputAttributes.add(new ComponentAttribute("label", "等价于原生input aria-label属性", "enum", "-"));
        inputAttributes.add(new ComponentAttribute("input-style", "input元素或textarea元素的style", "string/object", "{}"));
        inputAttributes.add(new ComponentAttribute("class", "css类", "string", "-"));

        List<ComponentEvent> inputEvents = new ArrayList<>();
        inputEvents.add(new ComponentEvent("focus", "当选择器的输入框获得焦点时触发", "Function(event:FocusEvent) => void"));
        inputEvents.add(new ComponentEvent("blur", "当选择器的输入框失去焦点时触发", "Function(event:FocusEvent) => void"));
        inputEvents.add(new ComponentEvent("change", "仅当 modelValue 改变时，当输入框失去焦点或用户按Enter时触发", "Function(value:string|number,evt?:Event)=>void"));
        inputEvents.add(new ComponentEvent("input", "在 Input 值改变时触发", "Function(value: string | number) => void"));
        inputEvents.add(new ComponentEvent("clear", "在点击由 clearable 属性生成的清空按钮时触发", "Function(evt?: MouseEvent) => void"));

        List<ComponentSlot> inputSlots = new ArrayList<>();
        inputSlots.add(new ComponentSlot("prefix", "输入框头部内容，只对非type=\"textarea\"有效"));
        inputSlots.add(new ComponentSlot("suffix", "输入框尾部内容，只对非type=\"textarea\"有效"));
        inputSlots.add(new ComponentSlot("prepend", "输入框前置内容，只对非type=\"textarea\"有效"));
        inputSlots.add(new ComponentSlot("append", "输入框后置内容，只对非type=\"textarea\"有效"));
        inputSlots.add(new ComponentSlot("password-icon", "作为输入密码图标的内容，仅在show-password为true时生效。作用域变量为{ visible: boolean }"));


        List<ComponentExpose> inputExposes = new ArrayList<>();
        inputExposes.add(new ComponentExpose("blur", "使 input 失去焦点", "Function () => void"));
        inputExposes.add(new ComponentExpose("clear", "清除 input 值", "Function () => void"));
        inputExposes.add(new ComponentExpose("focus", "使 input 获取焦点", "Function () => void"));
        inputExposes.add(new ComponentExpose("inptu", "Input HTML 元素", "Ref<HTMLInputElement>"));
        inputExposes.add(new ComponentExpose("ref", "HTML元素 input 或 textarea", "Ref<HTMLInputElement|HTMLTextAreaElement>"));
        inputExposes.add(new ComponentExpose("resizeTextarea", "改变 textarea 大小", "Function () => void"));
        inputExposes.add(new ComponentExpose("select", "选中 input 中的文字", "Function () => void"));
        inputExposes.add(new ComponentExpose("textarea", "HTML textarea 元素", "Ref<HTMLTextAreaElement>"));
        inputExposes.add(new ComponentExpose("textareaStyle", "textarea 的样式", "Ref<StyleValue>"));
        inputExposes.add(new ComponentExpose("isComposing", "是否是输入 composing 状态", "Ref<boolean>"));

        addComponent("el-input", "输入框", "<el-input v-model=\"input\" placeholder=\"请输入内容\"></el-input>", inputAttributes, inputEvents, inputSlots, new ArrayList<>(), inputExposes);

        // el-select
        List<ComponentAttribute> selectAttributes = new ArrayList<>();
        selectAttributes.add(new ComponentAttribute("v-model", "选中项绑定值", "string/number/boolean/object/array", "-"));
        selectAttributes.add(new ComponentAttribute("placeholder", "占位符，默认为“Select”", "string", "-"));
        selectAttributes.add(new ComponentAttribute("disabled", "是否禁用", "boolean", "false"));
        selectAttributes.add(new ComponentAttribute("multiple", "是否多选", "boolean", "false"));
        selectAttributes.add(new ComponentAttribute("filterable", "Select组件是否可筛选", "boolean", "false"));
        selectAttributes.add(new ComponentAttribute("clearable", "是否可以清空选项", "boolean", "false"));
        selectAttributes.add(new ComponentAttribute("collapse-tags", "多选时是否将选中值按文字的形式展示", "boolean", "false"));
        selectAttributes.add(new ComponentAttribute("multiple-limit", "multiple属性设置为true时，代表多选场景下用户最多可以选择的项目数，为0则不限制", "number", "0"));
        selectAttributes.add(new ComponentAttribute("autocomplete", "Select输入框的原生autocomplete属性", "string", "off"));
        selectAttributes.add(new ComponentAttribute("automatic-dropdown", "对于不可搜索的 Select，是否在输入框获得焦点后自动弹出选项菜单", "boolean", "false"));
        selectAttributes.add(new ComponentAttribute("filter-method", "自定义筛选方法的第一个参数是当前输入的值。只有当filterable 设置为true时才会生效。", "Function(query: string)=>void", "-"));
        selectAttributes.add(new ComponentAttribute("remote", "其中的选项是否从服务器远程加载", "boolean", "false"));
        selectAttributes.add(new ComponentAttribute("remote-method", "当输入值发生变化时触发的函数。它的参数就是当前的输入值。当filterable设置为true时才会生效", "Function(query:string)=>void", "-"));
        selectAttributes.add(new ComponentAttribute("loading", "是否正在从远程获取数据", "boolean", "false"));
        selectAttributes.add(new ComponentAttribute("loading-text", "从服务器加载数据时显示的文本，默认为“Loading”", "string", "-"));
        selectAttributes.add(new ComponentAttribute("no-match-text", "搜索条件无匹配时显示的文字，也可以使用empty插槽设置，默认是“No matching data'”", "string", "-"));
        selectAttributes.add(new ComponentAttribute("no-data-text", "无选项时显示的文字，也可以使用 empty 插槽设置自定义内容，默认是 “No data”", "string", "-"));
        selectAttributes.add(new ComponentAttribute("popper-class", "为Select下拉菜单和标签提示设置自定义类名", "string", "-"));
//        selectAttributes.add(new ComponentAttribute("popper-append-to-body", null, null, "-"));
//        selectAttributes.add(new ComponentAttribute("popper-width", null, null, "-"));

        List<ComponentEvent> selectEvents = new ArrayList<>();
        selectEvents.add(new ComponentEvent("change", "值改变", "Function(value:string|number,evt?:Event)=>void"));
        selectEvents.add(new ComponentEvent("visible-change", "可视度改变", "Function(value:string|number,evt?:Event)=>void"));
        selectEvents.add(new ComponentEvent("remove-tag", null, null));
        selectEvents.add(new ComponentEvent("clear", null, null));
        selectEvents.add(new ComponentEvent("focus", null, null));
        selectEvents.add(new ComponentEvent("blur", null, null));

        List<ComponentSlot> selectSlots = new ArrayList<>();
        selectSlots.add(new ComponentSlot("default", "option组件列表"));
        selectSlots.add(new ComponentSlot("header", "下拉列表顶部的内容"));
        selectSlots.add(new ComponentSlot("footer", "下拉列表底部的内容"));
        selectSlots.add(new ComponentSlot("prefix", "Select 组件头部内容"));
        selectSlots.add(new ComponentSlot("empty", "无选项时的列表"));
        selectSlots.add(new ComponentSlot("tag", "作为Select 组件的内容时，子标签 data、selectDisabled和deleteTag是在版本2.10.3中新增的。"));
        selectSlots.add(new ComponentSlot("loading", "select组件自定义loading内容"));
        selectSlots.add(new ComponentSlot("label", "select组件自定义标签内容index 引入于2.11.2"));

        List<ComponentExpose> selectExposes = new ArrayList<>();
        selectExposes.add(new ComponentExpose("focus", "使选择器的输入框获取焦点", "Function()=>void"));
        selectExposes.add(new ComponentExpose("blur", "使选择器的输入框失去焦点，并隐藏下拉框", "Function()=>void"));
        selectExposes.add(new ComponentExpose("selectedLabel", "获取当前选中的标签", "ComputedRef<string|string[]>"));

        addComponent("el-select", "选择器", "<el-select v-model=\"value\" placeholder=\"请选择\">\n  <el-option label=\"选项1\" value=\"1\"/>\n</el-select>",
                selectAttributes, selectEvents, selectSlots, new ArrayList<>(), selectExposes);

        // el-option

        List<ComponentAttribute> optionAttributes = new ArrayList<>();
        optionAttributes.add(new ComponentAttribute("value", "选项的值", "string/number/object/boolean", "-"));
        optionAttributes.add(new ComponentAttribute("label", "选项的标签，若不设置则默认与value相同", "string/number", "-"));
        optionAttributes.add(new ComponentAttribute("disabled", "是否禁用该选项", "boolean", "false"));

        List<ComponentSlot> optionSlots = new ArrayList<>();
        optionSlots.add(new ComponentSlot("default", "默认插槽内容"));
        addComponent("el-option", "选择器选项", "<el-option label=\"标签\" value=\"值\"/>", optionAttributes, new ArrayList<>(), optionSlots);

        // radio
        List<ComponentAttribute> radioButtonAttributes = new ArrayList<>();
        radioButtonAttributes.add(new ComponentAttribute("label", "单选框的标签，如果value没有值，label则作为value使用", "string/number/boolean", ":::"));
        radioButtonAttributes.add(new ComponentAttribute("v-model", "选中项绑定值", "string/number/boolean", "-"));
        radioButtonAttributes.add(new ComponentAttribute("disabled", "是否禁用单选框", "boolean", "false"));
        radioButtonAttributes.add(new ComponentAttribute("border", "是否显示边框", "boolean", "false"));
        radioButtonAttributes.add(new ComponentAttribute("size", "单选框的尺寸", "enum", "-"));
        radioButtonAttributes.add(new ComponentAttribute("name", "原始 name 属性", "string", "-"));
        radioButtonAttributes.add(new ComponentAttribute("value", "单选框的值", "string/number/boolean", ":::"));

        List<ComponentEvent> radioButtonEvents = new ArrayList<>();
        radioButtonEvents.add(new ComponentEvent("change", "绑定值变化时触发的事件", "Function(value: string | number | boolean) => void"));

        List<ComponentSlot> radioButtonSlots = new ArrayList<>();
        radioButtonSlots.add(new ComponentSlot("default", "自定义默认内容"));

        addComponent("el-radio", "单选框", "<el-radio v-model=\"radio\" label=\"1\">备选项</el-radio>", radioButtonAttributes, radioButtonEvents, radioButtonSlots);

        List<ComponentAttribute> checkAttributes = new ArrayList<>();
        checkAttributes.add(new ComponentAttribute("label", "选中状态的值，只有在绑定对象类型为array时有效。 如果没有value，label则作为value使用", "string/number/boolean/object", "-"));
        checkAttributes.add(new ComponentAttribute("v-model", "选中项绑定值", "string/number/boolean", "-"));
        checkAttributes.add(new ComponentAttribute("disabled", "是否禁用", "boolean", "false"));
        checkAttributes.add(new ComponentAttribute("size", "Checkbox的尺寸", "enum,'large' | 'default' | 'small'", "default"));
        checkAttributes.add(new ComponentAttribute("border", "是否显示边框", "boolean", "false"));
        checkAttributes.add(new ComponentAttribute("checked", "当前是否勾选", "boolean", "false"));
        checkAttributes.add(new ComponentAttribute("indeterminate", "设置不确定状态，仅负责样式控制", "boolean", "false"));
        checkAttributes.add(new ComponentAttribute("true-label", "选中时的值", "string/number", "-"));
        checkAttributes.add(new ComponentAttribute("false-label", "没有选中时的值", "string/number", "-"));

        List<ComponentEvent> checkEvents = new ArrayList<>();
        checkEvents.add(new ComponentEvent("change", "当绑定值变化时触发的事件", "Function(value:string|number|boolean)=>void"));

        List<ComponentSlot> checkSlots = new ArrayList<>();
        checkSlots.add(new ComponentSlot("default", "自定义默认内容"));

        addComponent("el-checkbox", "复选框", "<el-checkbox v-model=\"checked\">备选项</el-checkbox>", checkAttributes, checkEvents, checkSlots);

        // table
        List<ComponentAttribute> tableAttributes = new ArrayList<>();
        tableAttributes.add(new ComponentAttribute("data", "表数据", "array any[]", "[]"));
        tableAttributes.add(new ComponentAttribute("stripe", "是否为斑马纹表格", "boolean", "false"));
        tableAttributes.add(new ComponentAttribute("border", "是否带有纵向边框", "boolean", "false"));
        tableAttributes.add(new ComponentAttribute("height", "表格高度。默认为自动高度。", "string/number", "-"));
        tableAttributes.add(new ComponentAttribute("max-height", "表格的最大高度", "string/number", "-"));
        tableAttributes.add(new ComponentAttribute("fit", "列的宽度是否自撑开", "boolean", "true"));
        tableAttributes.add(new ComponentAttribute("show-header", "是否显示表头", "boolean", "true"));
        tableAttributes.add(new ComponentAttribute("highlight-current-row", "是否高亮当前行", "boolean", "false"));
        tableAttributes.add(new ComponentAttribute("current-row-key", "当前行的key", "string/number", "-"));
        tableAttributes.add(new ComponentAttribute("row-class-name", "行的CSS类名的回调方法，也可以使用字符串为所有行设置一个固定的类名。", "function({row, rowIndex})/string", "-"));
        tableAttributes.add(new ComponentAttribute("row-style", "行样式的回调方法，也可以使用一个固定的Object为所有行设置一样的样式。", "function({row, rowIndex}) / object", "-"));
        tableAttributes.add(new ComponentAttribute("cell-style", "单元格的样式", "function({row, column, rowIndex, columnIndex}) / object", "-"));
        tableAttributes.add(new ComponentAttribute("header-row-style", "表头行的样式", "function({row, rowIndex}) / object", "-"));
        tableAttributes.add(new ComponentAttribute("header-cell-style", "表头行的样式的回调方法。", "function({row,column,rowIndex,columnIndex})/object", "-"));
        tableAttributes.add(new ComponentAttribute("default-expand-all", "是否默认展开所有行", "boolean", "false"));
        tableAttributes.add(new ComponentAttribute("expand-row-keys", "展开行的keys", "array", "-"));
        tableAttributes.add(new ComponentAttribute("default-sort", "默认排序列和顺序", "object", "-"));
        tableAttributes.add(new ComponentAttribute("tooltip-effect", "tooltip 的 effect", "enum,'dark' | 'light'", "dark"));
        tableAttributes.add(new ComponentAttribute("show-summary", "是否显示合计行", "boolean", "false"));
        tableAttributes.add(new ComponentAttribute("sum-text", "合计行第一列的文本", "string", "合计"));
        tableAttributes.add(new ComponentAttribute("summary-method", "自定义合计计算方法", "function({columns, data})", "-"));
        tableAttributes.add(new ComponentAttribute("span-method", "合并行或列的计算方法", "function({row, column, rowIndex, columnIndex})", "-"));
        tableAttributes.add(new ComponentAttribute("empty-text", "空数据时显示的文本", "string", "暂无数据"));
        tableAttributes.add(new ComponentAttribute("indent", "树状缩进宽度", "number", "16"));
        tableAttributes.add(new ComponentAttribute("lazy", "是否使用懒加载", "boolean", "false"));
        tableAttributes.add(new ComponentAttribute("load", "加载子数据的函数", "function(row, treeNode, resolve)", "-"));

        List<ComponentEvent> tableEvents = new ArrayList<>();
        tableEvents.add(new ComponentEvent("select", "当用户手动勾选数据行的复选框时触发", "Function(selection, row)"));
        tableEvents.add(new ComponentEvent("select-all", "当用户手动勾选全选复选框时触发", "Function(selection)"));
        tableEvents.add(new ComponentEvent("selection-change", "当选择项发生变化时触发", "Function(selection)"));
        tableEvents.add(new ComponentEvent("cell-mouse-enter", "当单元格hover进入时触发", "Function(row, column, cell, event)"));
        tableEvents.add(new ComponentEvent("cell-mouse-leave", "当单元格hover离开时触发", "Function(row, column, cell, event)"));
        tableEvents.add(new ComponentEvent("cell-click", "当单元格被点击时触发", "Function(row, column, cell, event)"));
        tableEvents.add(new ComponentEvent("cell-dblclick", "当单元格被双击时触发", "Function(row, column, cell, event)"));
        tableEvents.add(new ComponentEvent("row-click", "当某一行被点击时触发", "Function(row, column, event)"));
        tableEvents.add(new ComponentEvent("row-dblclick", "当某一行被双击时触发", "Function(row, column, event)"));
        tableEvents.add(new ComponentEvent("header-click", "当某一列的头部被点击时触发", "Function(column, event)"));
        tableEvents.add(new ComponentEvent("header-contextmenu", "当某一列的头部被右击时触发", "Function(column, event)"));
        tableEvents.add(new ComponentEvent("sort-change", "当排序条件发生变化时触发", "Function({ column, prop, order })"));
        tableEvents.add(new ComponentEvent("filter-change", "当过滤条件发生变化时触发", "Function(filters)"));
        tableEvents.add(new ComponentEvent("current-change", "当当前行发生变化时触发", "Function(currentRow, oldCurrentRow)"));
        tableEvents.add(new ComponentEvent("header-dragend", "当拖动表头结束是触发", "Function(newWidth, oldWidth, column, event)"));
        tableEvents.add(new ComponentEvent("expand-change", "当用户对某一行展开或者关闭时会触发", "Function(row, expanded)"));

        List<ComponentSlot> tableSlots = new ArrayList<>();
        tableSlots.add(new ComponentSlot("default", "自定义默认内容"));
        tableSlots.add(new ComponentSlot("append", "插入至表格最后一行之后的内容， 如果需要对表格的内容进行无限滚动操作，可能需要用到这个slot。 若表格有合计行，该slot会位于合计行之上。"));
        tableSlots.add(new ComponentSlot("empty", "当数据为空时自定义的内容"));

        addComponent("el-table", "表格", "<el-table :data=\"tableData\">\n  <el-table-column prop=\"name\" label=\"名称\"/>\n</el-table>", tableAttributes, tableEvents, tableSlots);

        // table-column
        List<ComponentAttribute> tableColumnAttributes = new ArrayList<>();
        tableColumnAttributes.add(new ComponentAttribute("type", "对应列的类型", "enum,'selection'|'index'|'expand'", "-"));
        tableColumnAttributes.add(new ComponentAttribute("index", "如果设置了type=index，可以通过该属性设置起始索引", "number/function(index)", "1"));
        tableColumnAttributes.add(new ComponentAttribute("label", "显示的标题", "string", "-"));
        tableColumnAttributes.add(new ComponentAttribute("prop", "对应列的字段名", "string", "-"));
        tableColumnAttributes.add(new ComponentAttribute("width", "对应列的宽度", "string/number", "-"));
        tableColumnAttributes.add(new ComponentAttribute("min-width", "对应列的最小宽度", "string/number", "-"));
        tableColumnAttributes.add(new ComponentAttribute("fixed", "固定列的位置", "enum,boolean,'left'|'right'", "-"));
        tableColumnAttributes.add(new ComponentAttribute("sortable", "对应列是否可以排序", "boolean/string", "false"));
        tableColumnAttributes.add(new ComponentAttribute("resizable", "对应列是否可以通过拖动改变宽度", "boolean", "true"));
        tableColumnAttributes.add(new ComponentAttribute("formatter", "用来格式化内容", "function(row, column, cellValue, index)", "-"));
        tableColumnAttributes.add(new ComponentAttribute("show-overflow-tooltip", "当内容过长被隐藏时显示 tooltip", "boolean / object", "false"));
        tableColumnAttributes.add(new ComponentAttribute("align", "对齐方式", "enum,'left'|'center'|'right'", "left"));
        tableColumnAttributes.add(new ComponentAttribute("header-align", "表头对齐方式", "enum,'left'|'center'|'right'", "-"));
        tableColumnAttributes.add(new ComponentAttribute("class-name", "列的类名", "string", "-"));

        List<ComponentEvent> tableColumnEvents = new ArrayList<>();
        tableColumnEvents.add(new ComponentEvent("header-click", "当点击表头时触发", "Function(column, event)"));
        tableColumnEvents.add(new ComponentEvent("resize-proxy-click", "当拖动表头改变宽度时触发", "Function(column, event)"));

        List<ComponentSlot> tableColumnSlots = new ArrayList<>();
        tableColumnSlots.add(new ComponentSlot("default", "自定义列的内容"));
        tableColumnSlots.add(new ComponentSlot("header", "自定义表头的内容"));
        tableColumnSlots.add(new ComponentSlot("filter-icon", "自定义filter图标"));
        tableColumnSlots.add(new ComponentSlot("expand", "展开列的自定义内容从v2.13.2开始支持expandable属性"));

        addComponent("el-table-column", "表格列", "<el-table-column prop=\"prop\" label=\"列标题\"/>", tableColumnAttributes, tableColumnEvents, tableColumnSlots);

        // el-tag
        List<ComponentAttribute> tagAttributes = new ArrayList<>();
        tagAttributes.add(new ComponentAttribute("type", "主题", "enum,'success'|'info'|'warning'|'danger'|'default'", "-"));
        tagAttributes.add(new ComponentAttribute("closable", "是否可关闭", "boolean", "false"));
        tagAttributes.add(new ComponentAttribute("hit", "是否有描边", "boolean", "false"));
        tagAttributes.add(new ComponentAttribute("color", "背景色", "string", "-"));
        tagAttributes.add(new ComponentAttribute("size", "尺寸", "enum,'large'|'default'|'small'", "-"));
        tagAttributes.add(new ComponentAttribute("effect", "主题，可选plain/dark/light/lighten", "enum,'plain'|'dark'|'light'|'lighten'", "light"));
        tagAttributes.add(new ComponentAttribute("disable-transitions", "是否禁用渐变动画", "boolean", "false"));
        tagAttributes.add(new ComponentAttribute("round", "是否为圆角", "boolean", "false"));

        List<ComponentEvent> tagEvents = new ArrayList<>();
        tagEvents.add(new ComponentEvent("close", "关闭 Tag 时触发", "(event)"));
        tagEvents.add(new ComponentEvent("click", "点击 Tag 时触发", "(event)"));

        List<ComponentSlot> tagSlots = new ArrayList<>();
        tagSlots.add(new ComponentSlot("default", "自定义默认内容"));

        addComponent("el-tag", "标签", "<el-tag>标签内容</el-tag>", tagAttributes, tagEvents, tagSlots);

        // el-progress 进度条
        List<ComponentAttribute> progressAttributes = new ArrayList<>();
        progressAttributes.add(new ComponentAttribute("percentage", "百分比，必填，0-100", "number", "0"));
        progressAttributes.add(new ComponentAttribute("type", "进度条类型", "enum,'line'|'circle'|'dashboard'", "line"));
        progressAttributes.add(new ComponentAttribute("stroke-width", "进度条的宽度", "number", "6"));
        progressAttributes.add(new ComponentAttribute("color", "进度条的颜色，支持 hex/rgb/hsl/hsla，优先级高于 status", "string/function(percentage)", "-"));
        progressAttributes.add(new ComponentAttribute("show-text", "是否显示进度条内的文字", "boolean", "true"));
        progressAttributes.add(new ComponentAttribute("text-inside", "进度条内的文字是否内置，仅type=line时有效", "boolean", "false"));
        progressAttributes.add(new ComponentAttribute("status", "进度条当前状态", "enum,'success'|'exception'|'warning'", "-"));
        progressAttributes.add(new ComponentAttribute("indeterminate", "是否为动画进度条", "boolean", "false"));
        progressAttributes.add(new ComponentAttribute("duration", "动画持续时间，单位毫秒，仅indeterminate时有效", "number", "3000"));

        List<ComponentEvent> progressEvents = new ArrayList<>();
        progressEvents.add(new ComponentEvent("change", "进度条百分比变化时触发", "Function(percentage)"));

        List<ComponentSlot> progressSlots = new ArrayList<>();
        progressSlots.add(new ComponentSlot("default", "自定义内容"));

        addComponent("el-progress", "进度条", "<el-progress :percentage=\"60\"/>", progressAttributes, progressEvents, progressSlots);

        // el-tree 树形控件
        List<ComponentAttribute> treeAttributes = new ArrayList<>();
        treeAttributes.add(new ComponentAttribute("data", "展示数据", "array", "-"));
        treeAttributes.add(new ComponentAttribute("props", "配置选项，具体看下表", "object", "-"));
        treeAttributes.add(new ComponentAttribute("node-key", "每个树节点用来作为唯一标识的属性，整棵树应该是唯一的", "string", "-"));
        treeAttributes.add(new ComponentAttribute("highlight-current", "是否高亮当前选中节点", "boolean", "false"));
        treeAttributes.add(new ComponentAttribute("default-expand-all", "是否默认展开所有节点", "boolean", "false"));
        treeAttributes.add(new ComponentAttribute("expand-on-click-node", "是否在点击节点时展开或收缩节点，默认为 true", "boolean", "true"));
        treeAttributes.add(new ComponentAttribute("auto-expand-parent", "展开节点时是否自动展开父节点", "boolean", "true"));
        treeAttributes.add(new ComponentAttribute("default-expanded-keys", "默认展开的节点的 key 的数组", "array", "-"));
        treeAttributes.add(new ComponentAttribute("default-checked-keys", "默认勾选的节点的 key 的数组", "array", "-"));
        treeAttributes.add(new ComponentAttribute("show-checkbox", "节点是否可被选择", "boolean", "false"));
        treeAttributes.add(new ComponentAttribute("check-strictly", "在显示复选框的情况下，是否严格的遵循父子不互相关联的做法", "boolean", "false"));
        treeAttributes.add(new ComponentAttribute("filter-node-method", "对树节点进行筛选时执行的方法，返回true表示此节点可用", "function(value, data, node)", "-"));
        treeAttributes.add(new ComponentAttribute("accordion", "是否每次只展开一个节点", "boolean", "false"));
        treeAttributes.add(new ComponentAttribute("indent", "相邻级节点间的水平缩进，单位为像素", "number", "16"));
        treeAttributes.add(new ComponentAttribute("lazy", "是否使用懒加载", "boolean", "false"));
        treeAttributes.add(new ComponentAttribute("load", "加载子树数据的方法，仅当 lazy 为 true 时生效", "function(node, resolve)", "-"));

        List<ComponentEvent> treeEvents = new ArrayList<>();
        treeEvents.add(new ComponentEvent("node-click", "节点被点击时的回调", "Function(data, node, instance)"));
        treeEvents.add(new ComponentEvent("node-contextmenu", "当某一节点被鼠标右键点击时触发", "Function(event, data, node, instance)"));
        treeEvents.add(new ComponentEvent("check-change", "当复选框被点击时触发", "Function(data, checked, indeterminate)"));
        treeEvents.add(new ComponentEvent("check", "当复选框状态改变时触发", "Function(data, node, instance)"));
        treeEvents.add(new ComponentEvent("current-change", "当前选中节点变化时触发", "Function(data, node)"));
        treeEvents.add(new ComponentEvent("node-expand", "节点被展开时触发", "Function(data, node, instance)"));
        treeEvents.add(new ComponentEvent("node-collapse", "节点被关闭时触发", "Function(data, node, instance)"));
        treeEvents.add(new ComponentEvent("node-drag-start", "节点开始拖拽时触发", "Function(node, event)"));
        treeEvents.add(new ComponentEvent("node-drag-end", "拖拽结束时触发", "Function(draggedNode, targetNode, event)"));
        treeEvents.add(new ComponentEvent("node-drop", "节点拖拽成功时触发", "Function(draggedNode, targetNode, direction, event)"));

        List<ComponentSlot> treeSlots = new ArrayList<>();
        treeSlots.add(new ComponentSlot("default", "自定义树节点的内容。"));
        treeSlots.add(new ComponentSlot("empty", "当数据为空时自定义的内容"));

        addComponent("el-tree", "树形控件", "<el-tree :data=\"data\" :props=\"defaultProps\"/>", treeAttributes, treeEvents, treeSlots);

        // el-pagination 分页
        List<ComponentAttribute> paginationAttributes = new ArrayList<>();
        paginationAttributes.add(new ComponentAttribute("total", "总条目数", "number", "-"));
        paginationAttributes.add(new ComponentAttribute("page-size", "每页显示条目数", "number", "10"));
        paginationAttributes.add(new ComponentAttribute("pager-count", "页码按钮的数量，当总页数超过该值时会折叠", "number", "7"));
        paginationAttributes.add(new ComponentAttribute("current-page", "当前页数，支持.sync 修饰符", "number", "1"));
        paginationAttributes.add(new ComponentAttribute("layout", "组件布局，子组件名用逗号分隔", "string", "prev,pager,next,jumper,->,total"));
        paginationAttributes.add(new ComponentAttribute("page-sizes", "每页显示个数选择器的选项设置", "number[]", "[10, 20, 30, 40, 50, 100]"));
        paginationAttributes.add(new ComponentAttribute("popper-class", "每页显示个数选择器的下拉类名", "string", "-"));
        paginationAttributes.add(new ComponentAttribute("prev-text", "替代图标显示的上一页文字", "string", "-"));
        paginationAttributes.add(new ComponentAttribute("next-text", "替代图标显示的下一页文字", "string", "-"));
        paginationAttributes.add(new ComponentAttribute("disabled", "是否禁用分页", "boolean", "false"));
        paginationAttributes.add(new ComponentAttribute("hide-on-single-page", "只有一页时是否隐藏", "boolean", "false"));

        List<ComponentEvent> paginationEvents = new ArrayList<>();
        paginationEvents.add(new ComponentEvent("current-change", "current-page改变时触发", "Function(currentPage)"));
        paginationEvents.add(new ComponentEvent("size-change", "page-size改变时触发", "Function(pageSize)"));
        paginationEvents.add(new ComponentEvent("prev-click", "用户点击上一页按钮时触发", "Function(currentPage)"));
        paginationEvents.add(new ComponentEvent("next-click", "用户点击下一页按钮时触发", "Function(currentPage)"));

        List<ComponentSlot> paginationSlots = new ArrayList<>();
        paginationSlots.add(new ComponentSlot("default", "自定义内容设置文案，需要在layout中列出slot"));


        addComponent("el-pagination", "分页", "<el-pagination :current-page=\"1\" :total=\"100\"/>", paginationAttributes, paginationEvents, paginationSlots);

        // el-menu 导航菜单
        List<ComponentAttribute> menuAttributes = new ArrayList<>();
        menuAttributes.add(new ComponentAttribute("mode", "菜单展示模式", "enum,'horizontal'|'vertical'", "vertical"));
        menuAttributes.add(new ComponentAttribute("default-active", "当前激活菜单的index", "string", "-"));
        menuAttributes.add(new ComponentAttribute("default-openeds", "当前打开的子菜单index的数组", "array", "-"));
        menuAttributes.add(new ComponentAttribute("unique-opened", "是否只保持一个子菜单的展开", "boolean", "false"));
        menuAttributes.add(new ComponentAttribute("menu-trigger", "子菜单展开的触发方式（仅mode为vertical 时有效）", "enum,'hover' | 'click'", "hover"));
        menuAttributes.add(new ComponentAttribute("collapse", "是否水平折叠收起菜单（仅mode为vertical时可用）", "boolean", "false"));
        menuAttributes.add(new ComponentAttribute("background-color", "菜单的背景色（仅支持hex格式）", "string", "-"));
        menuAttributes.add(new ComponentAttribute("text-color", "菜单的文字颜色（仅支持hex格式）", "string", "-"));
        menuAttributes.add(new ComponentAttribute("active-text-color", "当前激活菜单的文字颜色（仅支持hex格式）", "string", "-"));
        menuAttributes.add(new ComponentAttribute("ellipsis", "是否省略溢出菜单（仅horizontal模式有效）", "boolean", "true"));
        menuAttributes.add(new ComponentAttribute("ellipsis-icon", "省略图标组件名称", "string", "ArrowDown"));

        List<ComponentEvent> menuEvents = new ArrayList<>();
        menuEvents.add(new ComponentEvent("open", "子菜单展开的回调", "Function(index, indexPath)"));
        menuEvents.add(new ComponentEvent("close", "子菜单收起的回调", "Function(index, indexPath)"));
        menuEvents.add(new ComponentEvent("select", "菜单激活回调", "Function(index, indexPath, item)"));

        List<ComponentSlot> menuSlots = new ArrayList<>();
        menuSlots.add(new ComponentSlot("default", "自定义默认内容"));

        addComponent("el-menu", "导航菜单", "<el-menu default-active=\"1\">\n  <el-menu-item index=\"1\">导航</el-menu-item>\n</el-menu>", menuAttributes, menuEvents, menuSlots);

        // el-menu-item 菜单项
        List<ComponentAttribute> menuItemAttributes = new ArrayList<>();
        menuItemAttributes.add(new ComponentAttribute("index", "唯一标志", "string/null", "-"));
        menuItemAttributes.add(new ComponentAttribute("disabled", "是否禁用", "boolean", "false"));
        menuItemAttributes.add(new ComponentAttribute("icon", "图标类名", "string/component", "-"));
        menuItemAttributes.add(new ComponentAttribute("route", "Vue Router对象，支持 path/to/redirect等配置", "object", "-"));

        List<ComponentEvent> menuItemEvents = new ArrayList<>();
        menuItemEvents.add(new ComponentEvent("click", "点击菜单项时触发", "Function(index, indexPath, item)"));

        List<ComponentSlot> menuItemSlots = new ArrayList<>();
        menuItemSlots.add(new ComponentSlot("default", "自定义默认内容"));
        menuItemSlots.add(new ComponentSlot("title", "自定义标题内容"));

        addComponent("el-menu-item", "菜单项", "<el-menu-item index=\"1\">导航</el-menu-item>", menuItemAttributes, menuItemEvents, menuItemSlots);

        // el-breadcrumb 面包屑
        List<ComponentAttribute> breadcrumbAttributes = new ArrayList<>();
        breadcrumbAttributes.add(new ComponentAttribute("separator", "分隔符", "string", "/"));
        breadcrumbAttributes.add(new ComponentAttribute("separator-class", "分隔符的类名", "string", "-"));

        List<ComponentSlot> breadcrumbSlots = new ArrayList<>();
        breadcrumbSlots.add(new ComponentSlot("default", "自定义默认内容"));

        addComponent("el-breadcrumb", "面包屑", "<el-breadcrumb separator=\"/\">\n  <el-breadcrumb-item>首页</el-breadcrumb-item>\n</el-breadcrumb>", breadcrumbAttributes, new ArrayList<>(), breadcrumbSlots);

// el-breadcrumb-item 面包屑项
        List<ComponentAttribute> breadcrumbItemAttributes = new ArrayList<>();
        breadcrumbItemAttributes.add(new ComponentAttribute("to", "路由跳转对象，参考Vue Router的to", "string/object", "-"));
        breadcrumbItemAttributes.add(new ComponentAttribute("replace", "是否使用replace模式（router.replace）进行导航", "boolean", "false"));

        List<ComponentSlot> breadcrumbItemSlots = new ArrayList<>();
        breadcrumbItemSlots.add(new ComponentSlot("default", "自定义默认内容"));

        addComponent("el-breadcrumb-item", "面包屑项", "<el-breadcrumb-item>首页</el-breadcrumb-item>", breadcrumbItemAttributes, new ArrayList<>(), breadcrumbItemSlots);

// el-tabs 标签页
        List<ComponentAttribute> tabsAttributes = new ArrayList<>();
        tabsAttributes.add(new ComponentAttribute("v-model", "绑定当前激活的标签页名称", "string", "-"));
        tabsAttributes.add(new ComponentAttribute("type", "标签的类型", "enum,'card' | 'border-card' | ''", "-"));
        tabsAttributes.add(new ComponentAttribute("tab-position", "标签页的位置", "enum,'top' | 'right' | 'bottom' | 'left'", "top"));
        tabsAttributes.add(new ComponentAttribute("stretch", "标签的宽度是否自撑开", "boolean", "false"));
        tabsAttributes.add(new ComponentAttribute("animated", "是否使用 CSS3 动画（仅 line 类型有效）", "boolean", "false"));
        tabsAttributes.add(new ComponentAttribute("lazy", "标签是否延迟渲染", "boolean", "false"));

        List<ComponentEvent> tabsEvents = new ArrayList<>();
        tabsEvents.add(new ComponentEvent("tab-click", "tab被选中时触发", "Function(pane, ev)"));
        tabsEvents.add(new ComponentEvent("tab-change", "tab切换时触发", "Function(name)"));
        tabsEvents.add(new ComponentEvent("edit", "tab 新增或删除时触发", "Function(paneName, action)"));
        tabsEvents.add(new ComponentEvent("remove-tab", "点击tab的删除按钮时触发", "Function(paneName)"));

        List<ComponentSlot> tabsSlots = new ArrayList<>();
        tabsSlots.add(new ComponentSlot("default", "默认插槽"));
        tabsSlots.add(new ComponentSlot("add-icon", "自定义添加按钮图标"));
        tabsSlots.add(new ComponentSlot("addIcon", "自定义添加按钮图标"));

        addComponent("el-tabs", "标签页", "<el-tabs v-model=\"activeName\">\n  <el-tab-pane label=\"用户\" name=\"first\"></el-tab-pane>\n</el-tabs>", tabsAttributes, tabsEvents, tabsSlots);

// el-tab-pane 标签页面板
        List<ComponentAttribute> tabPaneAttributes = new ArrayList<>();
        tabPaneAttributes.add(new ComponentAttribute("label", "标签页标题", "string", "-"));
        tabPaneAttributes.add(new ComponentAttribute("name", "唯一标识，用于 v-model 绑定", "string", "-"));
        tabPaneAttributes.add(new ComponentAttribute("disabled", "是否禁用", "boolean", "false"));
        tabPaneAttributes.add(new ComponentAttribute("closable", "标签是否可关闭", "boolean", "false"));
        tabPaneAttributes.add(new ComponentAttribute("lazy", "内容是否延迟渲染", "boolean", "false"));

        List<ComponentEvent> tabPaneEvents = new ArrayList<>();
        tabPaneEvents.add(new ComponentEvent("click", "tab 被点击时触发", "Function(tab, ev)"));

        List<ComponentSlot> tabPaneSlots = new ArrayList<>();
        tabPaneSlots.add(new ComponentSlot("default", "Tab-pane 的内容"));
        tabPaneSlots.add(new ComponentSlot("label", "Tab-pane 的标题内容"));

        addComponent("el-tab-pane", "标签页面板", "<el-tab-pane label=\"标题\" name=\"name\">内容</el-tab-pane>", tabPaneAttributes, tabPaneEvents, tabPaneSlots);

// el-alert 提示
        List<ComponentAttribute> alertAttributes = new ArrayList<>();
        alertAttributes.add(new ComponentAttribute("title", "标题", "string", "-"));
        alertAttributes.add(new ComponentAttribute("type", "主题", "enum,'success' | 'warning' | 'info' | 'error'", "info"));
        alertAttributes.add(new ComponentAttribute("description", "描述性文字", "string", "-"));
        alertAttributes.add(new ComponentAttribute("closable", "是否显示关闭按钮", "boolean", "true"));
        alertAttributes.add(new ComponentAttribute("show-icon", "是否显示类型图标", "boolean", "false"));
        alertAttributes.add(new ComponentAttribute("center", "内容是否居中", "boolean", "false"));
        alertAttributes.add(new ComponentAttribute("close-text", "自定义关闭按钮文本", "string", "-"));
        alertAttributes.add(new ComponentAttribute("closeable", "是否可关闭（ closable 的别名）", "boolean", "true"));
        alertAttributes.add(new ComponentAttribute("effect", "提供的主题", "enum,'light' | 'dark'", "light"));

        List<ComponentEvent> alertEvents = new ArrayList<>();
        alertEvents.add(new ComponentEvent("close", "关闭alert时触发", "Function(event)"));

        List<ComponentSlot> alertSlots = new ArrayList<>();
        alertSlots.add(new ComponentSlot("default", "Alert 内容描述"));
        alertSlots.add(new ComponentSlot("title", "标题的内容"));
        alertSlots.add(new ComponentSlot("icon", "icon 的内容"));

        addComponent("el-alert", "提示", "<el-alert title=\"成功提示\" type=\"success\"/>", alertAttributes, alertEvents, alertSlots);

// el-dialog 对话框
        List<ComponentAttribute> dialogAttributes = new ArrayList<>();
        dialogAttributes.add(new ComponentAttribute("title", "对话框标题", "string", "-"));
        dialogAttributes.add(new ComponentAttribute("v-model", "是否显示对话框，支持 .sync 修饰符", "boolean", "false"));
        dialogAttributes.add(new ComponentAttribute("width", "对话框宽度", "string/number", "50%"));
        dialogAttributes.add(new ComponentAttribute("top", "对话框距离顶部的距离（仅在 fullscreen 为 false 时有效）", "string", "15vh"));
        dialogAttributes.add(new ComponentAttribute("modal", "是否需要遮罩层", "boolean", "true"));
        dialogAttributes.add(new ComponentAttribute("modal-append-to-body", "遮罩层是否插入至 body 元素上", "boolean", "true"));
        dialogAttributes.add(new ComponentAttribute("append-to-body", "对话框是否插入至 body 元素上", "boolean", "false"));
        dialogAttributes.add(new ComponentAttribute("lock-scroll", "是否在对话框打开时锁定 body 滚动", "boolean", "true"));
        dialogAttributes.add(new ComponentAttribute("close-on-click-modal", "是否可以通过点击 modal 关闭对话框", "boolean", "true"));
        dialogAttributes.add(new ComponentAttribute("close-on-press-escape", "是否可以通过按下 ESC 关闭对话框", "boolean", "true"));
        dialogAttributes.add(new ComponentAttribute("show-close", "是否显示关闭按钮", "boolean", "true"));
        dialogAttributes.add(new ComponentAttribute("destroy-on-close", "关闭时是否销毁对话框中的元素", "boolean", "false"));
        dialogAttributes.add(new ComponentAttribute("center", "是否居中对齐", "boolean", "false"));
        dialogAttributes.add(new ComponentAttribute("align-center", "是否垂直居中对齐", "boolean", "false"));
        dialogAttributes.add(new ComponentAttribute("fullscreen", "是否为全屏对话框", "boolean", "false"));
        dialogAttributes.add(new ComponentAttribute("draggable", "对话框是否可拖拽", "boolean", "false"));
        dialogAttributes.add(new ComponentAttribute("overflow", "是否超出视口顶部或底部", "boolean", "false"));

        List<ComponentEvent> dialogEvents = new ArrayList<>();
        dialogEvents.add(new ComponentEvent("open", "对话框打开的回调", "Function() => void"));
        dialogEvents.add(new ComponentEvent("opened", "Dialog打开动画结束时的回调", "Function() => void"));
        dialogEvents.add(new ComponentEvent("close", "对话框关闭的回调", "Function() => void"));
        dialogEvents.add(new ComponentEvent("closed", "对话框关闭动画结束时的回调", "Function() => void"));
        dialogEvents.add(new ComponentEvent("open-auto-focus", "输入焦点聚焦在 Dialog 内容时的回调", "Function() => void"));
        dialogEvents.add(new ComponentEvent("close-auto-focus", "输入焦点从 Dialog 内容失焦时的回调", "Function() => void"));

        List<ComponentSlot> dialogSlots = new ArrayList<>();
        dialogSlots.add(new ComponentSlot("default", "对话框的默认内容"));
        dialogSlots.add(new ComponentSlot("header", "对话框标题的内容；会替换标题部分，但不会移除关闭按钮。"));
        dialogSlots.add(new ComponentSlot("footer", "Dialog 按钮操作区的内容"));
        dialogSlots.add(new ComponentSlot("title", "与 header 作用相同 请使用 header"));


        addComponent("el-dialog", "对话框", "<el-dialog title=\"标题\" v-model=\"dialogVisible\">\n  内容区域\n</el-dialog>", dialogAttributes, dialogEvents, dialogSlots);

// el-drawer 抽屉
        List<ComponentAttribute> drawerAttributes = new ArrayList<>();
        drawerAttributes.add(new ComponentAttribute("title", "标题", "string", "-"));
        drawerAttributes.add(new ComponentAttribute("v-model", "是否显示抽屉，支持 .sync 修饰符", "boolean", "false"));
        drawerAttributes.add(new ComponentAttribute("direction", "抽屉打开的方向", "enum,'ltr' | 'rtl' | 'ttb' | 'btt'", "rtl"));
        drawerAttributes.add(new ComponentAttribute("size", "抽屉的尺寸（支持百分比和像素值）", "string/number", "30%"));
        drawerAttributes.add(new ComponentAttribute("with-header", "是否有头部区域", "boolean", "true"));
        drawerAttributes.add(new ComponentAttribute("modal", "是否需要遮罩层", "boolean", "true"));
        drawerAttributes.add(new ComponentAttribute("modal-append-to-body", "遮罩层是否插入至 body 元素上", "boolean", "true"));
        drawerAttributes.add(new ComponentAttribute("append-to-body", "抽屉是否插入至 body 元素上", "boolean", "false"));
        drawerAttributes.add(new ComponentAttribute("lock-scroll", "是否在抽屉打开时锁定 body 滚动", "boolean", "true"));
        drawerAttributes.add(new ComponentAttribute("close-on-click-modal", "是否可以通过点击 modal 关闭抽屉", "boolean", "true"));
        drawerAttributes.add(new ComponentAttribute("close-on-press-escape", "是否可以通过按下 ESC 关闭抽屉", "boolean", "true"));
        drawerAttributes.add(new ComponentAttribute("show-close", "是否显示关闭按钮", "boolean", "true"));
        drawerAttributes.add(new ComponentAttribute("destroy-on-close", "关闭时是否销毁抽屉中的元素", "boolean", "false"));
        drawerAttributes.add(new ComponentAttribute("wrapperClosable", "点击遮罩层是否可以关闭", "boolean", "true"));
        drawerAttributes.add(new ComponentAttribute("z-index", "遮罩层的 z-index", "number", "-"));

        List<ComponentEvent> drawerEvents = new ArrayList<>();
        drawerEvents.add(new ComponentEvent("open", "抽屉打开的回调", "Function() => void"));
        drawerEvents.add(new ComponentEvent("opened", "Drawer打开动画结束时的回调", "Function() => void"));
        drawerEvents.add(new ComponentEvent("close", "Drawer关闭的回调", "Function() => void"));
        drawerEvents.add(new ComponentEvent("closed", "Drawer关闭动画结束时的回调", "Function() => void"));
        drawerEvents.add(new ComponentEvent("open-auto-focus", "输入焦点聚焦在 Drawer 内容时的回调", "Function() => void"));
        drawerEvents.add(new ComponentEvent("close-auto-focus", "输入焦点从 Drawer 内容失焦时的回调", "Function() => void"));
        drawerEvents.add(new ComponentEvent("resize-start", "当开始调整大小时触发（当启用 resizable 时）", "Function(evt: MouseEvent, size: number) => void"));
        drawerEvents.add(new ComponentEvent("resize", "modelValue 调整大小时触发（启用 resizable 时）", "Function(evt: MouseEvent, size: number) => void"));
        drawerEvents.add(new ComponentEvent("resize-end", "当调整大小结束时触发（当启用 resizable 时）", "Function(evt: MouseEvent, size: number) => void"));

        List<ComponentSlot> drawerSlots = new ArrayList<>();
        drawerSlots.add(new ComponentSlot("default", "Drawer 的内容"));
        drawerSlots.add(new ComponentSlot("header", "Drawer 标题的内容；会替换标题部分，但不会移除关闭按钮。"));
        drawerSlots.add(new ComponentSlot("footer", "Drawer 页脚部分"));
        drawerSlots.add(new ComponentSlot("title", "与 header 作用相同 请使用 header"));

        addComponent("el-drawer", "抽屉", "<el-drawer title=\"标题\" v-model=\"drawer\">\n  内容区域\n</el-drawer>", drawerAttributes, drawerEvents, drawerSlots);

// el-form 表单
        List<ComponentAttribute> formAttributes = new ArrayList<>();
        formAttributes.add(new ComponentAttribute("model", "表单数据对象", "object", "-"));
        formAttributes.add(new ComponentAttribute("rules", "表单验证规则", "object", "-"));
        formAttributes.add(new ComponentAttribute("label-position", "标签位置", "enum,'left' | 'right' | 'top'", "right"));
        formAttributes.add(new ComponentAttribute("label-width", "标签的宽度", "string/number", "-"));
        formAttributes.add(new ComponentAttribute("label-suffix", "标签的后缀", "string", "-"));
        formAttributes.add(new ComponentAttribute("hide-required-asterisk", "是否隐藏必填字段的星号标记", "boolean", "false"));
        formAttributes.add(new ComponentAttribute("show-message", "是否显示校验错误信息", "boolean", "true"));
        formAttributes.add(new ComponentAttribute("inline-message", "是否以行内形式展示校验信息", "boolean", "false"));
        formAttributes.add(new ComponentAttribute("status-icon", "是否在输入框中显示校验结果反馈图标", "boolean", "false"));
        formAttributes.add(new ComponentAttribute("validate-on-rule-change", "是否在 rules 属性改变后立即触发一次验证", "boolean", "true"));
        formAttributes.add(new ComponentAttribute("size", "表单组件的尺寸", "enum,'large' | 'default' | 'small'", "-"));
        formAttributes.add(new ComponentAttribute("disabled", "是否禁用该表单内的所有组件", "boolean", "false"));
        formAttributes.add(new ComponentAttribute("scroll-to-error", "是否在验证失败时滚动到错误字段", "boolean", "false"));
        formAttributes.add(new ComponentAttribute("scroll-into-view", "验证失败时滚动到指定字段", "string", "-"));

        List<ComponentEvent> formEvents = new ArrayList<>();
        formEvents.add(new ComponentEvent("validate", "任一表单项被校验后触发", "Function(prop: FormItemProp, isValid: boolean, message: string) => void"));

        List<ComponentSlot> formSlots = new ArrayList<>();
        formSlots.add(new ComponentSlot("default", "自定义默认内容"));

        List<ComponentExpose> formExposes = new ArrayList<>();
        formExposes.add(new ComponentExpose("validate", "对整个表单的内容进行验证。 接收一个回调函数，或返回Promise。", "Function(callback?: FormValidateCallback) => Promise<void>"));
        formExposes.add(new ComponentExpose("validateField", "验证具体的某个字段。", "Function(props?: Arrayable<FormItemProp> | undefined, callback?: FormValidateCallback | undefined) => FormValidationResult"));
        formExposes.add(new ComponentExpose("resetFields", "重置该表单项，将其值重置为初始值，并移除校验结果", "Function(props?: Arrayable<FormItemProp> | undefined) => void"));
        formExposes.add(new ComponentExpose("scrollToField", "滚动到指定的字段", "Function(prop: FormItemProp) => void"));
        formExposes.add(new ComponentExpose("clearValidate", "清理某个字段的表单验证信息。", "Function(props?: Arrayable<FormItemProp> | undefined) => void"));
        formExposes.add(new ComponentExpose("fields", "获取所有字段的 context。", "array FormItemContext[]"));
        formExposes.add(new ComponentExpose("getField", "获取字段的 context", "Function(prop: FormItemProp) => FormItemContext | undefined"));
        formExposes.add(new ComponentExpose("setInitialValues", "设置表单字段的初始值。 当调用 resetFields 时，字段将重置为这些值。", "Function(initModel: Record<string, any>) => void"));

        addComponent("el-form", "表单",
                "<el-form :model=\"form\" :rules=\"rules\">\n  <el-form-item label=\"名称\" prop=\"name\">\n<el-input v-model=\"form.name\"/>\n  </el-form-item>\n</el-form>", formAttributes, formEvents, formSlots, new ArrayList<>(), formExposes);

// el-form-item 表单项
        List<ComponentAttribute> formItemAttributes = new ArrayList<>();
        formItemAttributes.add(new ComponentAttribute("label", "标签文本", "string", "-"));
        formItemAttributes.add(new ComponentAttribute("prop", "表单域 model 字段，在使用 validate、resetFields 方法时必填", "string", "-"));
        formItemAttributes.add(new ComponentAttribute("rules", "表单验证规则", "object/array", "-"));
        formItemAttributes.add(new ComponentAttribute("error", "表单域验证错误信息，设置该值会使表单验证状态变为 error 并显示该错误信息", "string", "-"));
        formItemAttributes.add(new ComponentAttribute("required", "是否必填，如不设置，则会根据校验规则自动生成", "boolean", "false"));
        formItemAttributes.add(new ComponentAttribute("inline-message", "以行内形式展示校验信息", "boolean", "false"));
        formItemAttributes.add(new ComponentAttribute("show-message", "是否显示校验错误信息", "boolean", "true"));
        formItemAttributes.add(new ComponentAttribute("size", "表单组件的尺寸", "enum,'large' | 'default' | 'small'", "-"));
        formItemAttributes.add(new ComponentAttribute("style", "自定义样式", "string/object", "-"));
        formItemAttributes.add(new ComponentAttribute("class", "自定义类名", "string", "-"));

        List<ComponentEvent> formItemEvents = new ArrayList<>();
        formItemEvents.add(new ComponentEvent("validate", "表单字段验证结果回调", "(state, error)"));

        List<ComponentSlot> formItemSlots = new ArrayList<>();
        formItemSlots.add(new ComponentSlot("default", "表单的内容。"));
        formItemSlots.add(new ComponentSlot("label", "标签位置显示的内容"));
        formItemSlots.add(new ComponentSlot("error", "验证错误信息的显示内容"));

        List<ComponentExpose> formItemExposes = new ArrayList<>();
        formItemExposes.add(new ComponentExpose("size", "表单项大小", "ComputedRef<'' | 'large' | 'default' | 'small'>"));
        formItemExposes.add(new ComponentExpose("validateMessage", "校验消息", "Ref<string>"));
        formItemExposes.add(new ComponentExpose("validateState", "校验状态", "Ref<'' | 'error' | 'validating' | 'success'>"));
        formItemExposes.add(new ComponentExpose("validate", "验证表单项", "Function(trigger: string, callback?: FormValidateCallback | undefined) => FormValidationResult"));
        formItemExposes.add(new ComponentExpose("resetField", "对该表单项进行重置，将其值重置为初始值并移除校验结果", "Function() => void"));
        formItemExposes.add(new ComponentExpose("clearValidate", "移除该表单项的校验结果", "Function() => void"));
        formItemExposes.add(new ComponentExpose("setInitialValue", "设置表单字段的初始值。 当调用 resetFields 时，字段将重置为这些值。", "Function(value: any) => void"));

        addComponent("el-form-item", "表单项", "<el-form-item label=\"名称\" prop=\"name\">\n  <el-input v-model=\"form.name\"/>\n</el-form-item>", formItemAttributes, formItemEvents, formItemSlots, new ArrayList<>(), formExposes);

// el-switch 开关
        List<ComponentAttribute> switchAttributes = new ArrayList<>();
        switchAttributes.add(new ComponentAttribute("v-model", "绑定值", "boolean / string / number", "-"));
        switchAttributes.add(new ComponentAttribute("disabled", "是否禁用", "boolean", "false"));
        switchAttributes.add(new ComponentAttribute("loading", "是否显示加载中", "boolean", "false"));
        switchAttributes.add(new ComponentAttribute("width", "switch 的宽度（像素）", "number", "40"));
        switchAttributes.add(new ComponentAttribute("inline-prompt", "图标和文字是否显示在圆形内", "boolean", "false"));
        switchAttributes.add(new ComponentAttribute("active-icon", "打开时显示的图标组件名称", "string/component", "-"));
        switchAttributes.add(new ComponentAttribute("inactive-icon", "关闭时显示的图标组件名称", "string/component", "-"));
        switchAttributes.add(new ComponentAttribute("active-color", "打开时的背景色", "string", "#409eff"));
        switchAttributes.add(new ComponentAttribute("inactive-color", "关闭时的背景色", "string", "#c0ccda"));
        switchAttributes.add(new ComponentAttribute("active-text", "打开时的文字描述", "string", "-"));
        switchAttributes.add(new ComponentAttribute("inactive-text", "关闭时的文字描述", "string", "-"));
        switchAttributes.add(new ComponentAttribute("active-value", "打开时的值", "boolean / string / number", "true"));
        switchAttributes.add(new ComponentAttribute("inactive-value", "关闭时的值", "boolean / string / number", "false"));
        switchAttributes.add(new ComponentAttribute("name", "switch 对应的 name 属性", "string", "-"));
        switchAttributes.add(new ComponentAttribute("validate-event", "是否触发表单校验", "boolean", "true"));

        List<ComponentEvent> switchEvents = new ArrayList<>();
        switchEvents.add(new ComponentEvent("change", "switch 状态发生变化时的回调函数", "(value)"));
        switchEvents.add(new ComponentEvent("update:modelValue", "modelValue 变化时触发", "(value)"));

        List<ComponentSlot> switchSlots = new ArrayList<>();
        switchSlots.add(new ComponentSlot("active-action", "自定义active行为"));
        switchSlots.add(new ComponentSlot("inactive-action", "自定义inactive行为"));
        switchSlots.add(new ComponentSlot("active", "自定义 on 状态的内容"));
        switchSlots.add(new ComponentSlot("inactive", "自定义 off 状态的内容"));

        List<ComponentExpose> switchExposes = new ArrayList<>();
        switchExposes.add(new ComponentExpose("focus", "手动 focus 到 switch 组件", "Function() => void"));


        addComponent("el-switch", "开关", "<el-switch v-model=\"value\"/>", switchAttributes, switchEvents, switchSlots, new ArrayList<>(), switchExposes);

// el-slider 滑块
        List<ComponentAttribute> sliderAttributes = new ArrayList<>();
        sliderAttributes.add(new ComponentAttribute("v-model", "绑定值", "number / array", "-"));
        sliderAttributes.add(new ComponentAttribute("min", "最小值", "number", "0"));
        sliderAttributes.add(new ComponentAttribute("max", "最大值", "number", "100"));
        sliderAttributes.add(new ComponentAttribute("step", "步长", "number", "1"));
        sliderAttributes.add(new ComponentAttribute("show-input", "是否显示输入框（仅在非范围选择时有效）", "boolean", "false"));
        sliderAttributes.add(new ComponentAttribute("show-input-controls", "在显示输入框的情况下，是否显示输入框的控制按钮", "boolean", "true"));
        sliderAttributes.add(new ComponentAttribute("input-size", "输入框的尺寸", "enum,'large' | 'medium' | 'small' | 'mini'", "small"));
        sliderAttributes.add(new ComponentAttribute("show-stops", "是否显示间断点", "boolean", "false"));
        sliderAttributes.add(new ComponentAttribute("show-tooltip", "是否显示 tooltip", "boolean", "true"));
        sliderAttributes.add(new ComponentAttribute("format-tooltip", "格式化 tooltip 内容", "function(value)", "-"));
        sliderAttributes.add(new ComponentAttribute("range", "是否为范围选择", "boolean", "false"));
        sliderAttributes.add(new ComponentAttribute("vertical", "是否为垂直模式", "boolean", "false"));
        sliderAttributes.add(new ComponentAttribute("height", "滑轨高度（垂直模式时使用）", "string", "-"));
        sliderAttributes.add(new ComponentAttribute("label", "用于屏幕阅读器", "string", "-"));
        sliderAttributes.add(new ComponentAttribute("debounce", "输入时的防抖延迟（毫秒）", "number", "300"));
        sliderAttributes.add(new ComponentAttribute("tooltip-class", "tooltip 的自定义类名", "string", "-"));
        sliderAttributes.add(new ComponentAttribute("marks", "标记，key 为数值，value 为内容", "object", "-"));

        List<ComponentEvent> sliderEvents = new ArrayList<>();
        sliderEvents.add(new ComponentEvent("change", "值改变时触发（使用鼠标拖曳时，只在松开鼠标后触发）", "Function(value: Arrayable<number>) => boolean"));
        sliderEvents.add(new ComponentEvent("input", "数据改变时触发（使用鼠标拖曳时，活动过程实时触发）", "Function(value: Arrayable<number>) => boolean"));

        addComponent("el-slider", "滑块", "<el-slider v-model=\"value\"/>", sliderAttributes, sliderEvents, new ArrayList<>());

        //TODO

// el-time-picker 时间选择器
        List<ComponentAttribute> timePickerAttributes = new ArrayList<>();
        timePickerAttributes.add(new ComponentAttribute("v-model", "绑定值", "Date/string/number", "-"));
        timePickerAttributes.add(new ComponentAttribute("placeholder", "非范围选择时的占位文本", "string", "-"));
        timePickerAttributes.add(new ComponentAttribute("disabled", "是否禁用", "boolean", "false"));
        timePickerAttributes.add(new ComponentAttribute("editable", "文本框是否可输入", "boolean", "true"));
        timePickerAttributes.add(new ComponentAttribute("clearable", "是否显示清除按钮", "boolean", "true"));
        timePickerAttributes.add(new ComponentAttribute("size", "输入框尺寸", "enum,'large'|'default' | 'small'", "-"));
        timePickerAttributes.add(new ComponentAttribute("format", "显示在输入框中的格式", "string", "HH:mm:ss"));
        timePickerAttributes.add(new ComponentAttribute("value-format", "绑定值的格式，不指定则绑定值为 Date 对象", "string", "-"));
        timePickerAttributes.add(new ComponentAttribute("default-value", "选择器打开时默认显示的时间", "Date / string / number", "-"));
        timePickerAttributes.add(new ComponentAttribute("prefix-icon", "自定义前缀图标", "string/component", "Clock"));
        timePickerAttributes.add(new ComponentAttribute("clear-icon", "自定义清除图标", "string/component", "CircleClose"));
        timePickerAttributes.add(new ComponentAttribute("is-range", "是否为时间范围选择", "boolean", "false"));
        timePickerAttributes.add(new ComponentAttribute("arrow-control", "是否使用箭头进行时间选择", "boolean", "false"));
        timePickerAttributes.add(new ComponentAttribute("align", "对齐方式", "enum,'left'|'center' | 'right'", "left"));
        timePickerAttributes.add(new ComponentAttribute("popper-class", "下拉框的类名", "string", "-"));
        timePickerAttributes.add(new ComponentAttribute("range-separator", "范围选择分隔符", "string", "-"));
        timePickerAttributes.add(new ComponentAttribute("default-start-time", "范围选择时开始日期的默认时刻", "string", "-"));
        timePickerAttributes.add(new ComponentAttribute("default-end-time", "范围选择时结束日期的默认时刻", "string", "-"));

        List<ComponentEvent> timePickerEvents = new ArrayList<>();
        timePickerEvents.add(new ComponentEvent("change", "选中值发生变化时触发", "Function(val: number | string | Date | [number, number] | [string, string] | [Date, Date]) => void"));
        timePickerEvents.add(new ComponentEvent("blur", "输入框失去焦点时触发", "Function(e: FocusEvent) => void"));
        timePickerEvents.add(new ComponentEvent("focus", "输入框获得焦点时触发", "Function(e: FocusEvent) => void"));
        timePickerEvents.add(new ComponentEvent("clear", "可清空的模式下用户点击清空按钮时触发", "Function() => void"));
        timePickerEvents.add(new ComponentEvent("visible-change", "当TimePicker的下拉列表出现/消失时触发", "Function(visibility: boolean) => void"));

        List<ComponentExpose> timePickerExposes = new ArrayList<>();
        timePickerExposes.add(new ComponentExpose("focus", "使组件获取焦点", "Function() => void"));
        timePickerExposes.add(new ComponentExpose("blur", "使组件失去焦点", "Function() => void"));
        timePickerExposes.add(new ComponentExpose("handleOpen", "打开时间选择器弹窗", "Function() => void"));
        timePickerExposes.add(new ComponentExpose("handleClose", "关闭时间选择器弹窗", "Function() => void"));

        addComponent("el-time-picker", "时间选择器", "<el-time-picker v-model=\"value\" placeholder=\"选择时间\"/>",
                timePickerAttributes, timePickerEvents, new ArrayList<>(), new ArrayList<>(), timePickerExposes);

// el-date-picker 日期选择器
        List<ComponentAttribute> datePickerAttributes = new ArrayList<>();
        datePickerAttributes.add(new ComponentAttribute("v-model", "绑定值", "Date / string / number / array", "-"));
        datePickerAttributes.add(new ComponentAttribute("type", "显示类型", "enum,'year' | 'month' | 'date' | 'dates' | 'week' | 'datetime' | 'datetimerange' | 'daterange' | 'monthrange'", "date"));
        datePickerAttributes.add(new ComponentAttribute("placeholder", "非范围选择时的占位文本", "string", "-"));
        datePickerAttributes.add(new ComponentAttribute("disabled", "是否禁用", "boolean", "false"));
        datePickerAttributes.add(new ComponentAttribute("clearable", "是否显示清除按钮", "boolean", "true"));
        datePickerAttributes.add(new ComponentAttribute("size", "输入框尺寸", "enum,'large' | 'default' | 'small'", "-"));
        datePickerAttributes.add(new ComponentAttribute("format", "显示在输入框中的格式", "string", "YYYY-MM-DD"));
        datePickerAttributes.add(new ComponentAttribute("value-format", "绑定值的格式，不指定则绑定值为 Date 对象", "string", "-"));
        datePickerAttributes.add(new ComponentAttribute("date-format", "仅支持 date 类型显示的格式", "string", "-"));
        datePickerAttributes.add(new ComponentAttribute("prepend", "输入框前置内容", "string", "-"));
        datePickerAttributes.add(new ComponentAttribute("append", "输入框后置内容", "string", "-"));
        datePickerAttributes.add(new ComponentAttribute("start-placeholder", "范围选择时开始日期的占位文本", "string", "-"));
        datePickerAttributes.add(new ComponentAttribute("end-placeholder", "范围选择时结束日期的占位文本", "string", "-"));
        datePickerAttributes.add(new ComponentAttribute("default-value", "选择器打开时默认显示的日期", "Date / string / number / array", "-"));
        datePickerAttributes.add(new ComponentAttribute("default-time", "范围选择时选中日期所使用的时刻", "Date / array", "-"));
        datePickerAttributes.add(new ComponentAttribute("unlink-panels", "在范围选择时取消两个日期面板之间的联动", "boolean", "false"));
        datePickerAttributes.add(new ComponentAttribute("prefix-icon", "自定义前缀图标", "string/component", "Calendar"));
        datePickerAttributes.add(new ComponentAttribute("clear-icon", "自定义清除图标", "string/component", "CircleClose"));
        datePickerAttributes.add(new ComponentAttribute("shortcuts", "设置快捷选项，需要传入数组", "array[{text, onClick}]", "-"));
        datePickerAttributes.add(new ComponentAttribute("disabled-date", "设置禁用日期，参数为当前日期，需要返回 Boolean", "function(Date)", "-"));
        datePickerAttributes.add(new ComponentAttribute("cell-class-name", "设置日期单元格 className", "function(Date)", "-"));
        datePickerAttributes.add(new ComponentAttribute("calendars", "日历年数量，仅在 type=monthrange 时有效", "number", "2"));

        List<ComponentEvent> datePickerEvents = new ArrayList<>();
        datePickerEvents.add(new ComponentEvent("change", "选中值发生变化时触发", "Function(val: typeof v-model) => void"));
        datePickerEvents.add(new ComponentEvent("blur", "输入框失去焦点时触发", "Function(e: FocusEvent) => void"));
        datePickerEvents.add(new ComponentEvent("focus", "输入框获得焦点时触发", "Function(e: FocusEvent) => void"));
        datePickerEvents.add(new ComponentEvent("clear", "当点击清除按钮时触发", "Function() => void"));
        datePickerEvents.add(new ComponentEvent("calendar-change", "在日历所选日期更改时触发 仅用于 range", "Function(val: [Date, null | Date]) => void"));
        datePickerEvents.add(new ComponentEvent("panel-change", "当日期面板改变时触发。", "Function(date: Date | [Date, Date], mode: 'month' | 'year', view?: string) => void"));
        datePickerEvents.add(new ComponentEvent("visible-change", "当 DatePicker 的下拉列表出现/消失时触发。", "Function(visibility: boolean) => void"));

        List<ComponentSlot> datePickerSlots = new ArrayList<>();
        datePickerSlots.add(new ComponentSlot("default", "自定义单元格内容"));
        datePickerSlots.add(new ComponentSlot("range-separator", "自定义范围分割符内容"));
        datePickerSlots.add(new ComponentSlot("prev-month", "上个月的图标"));
        datePickerSlots.add(new ComponentSlot("next-month", "下个月的图标"));
        datePickerSlots.add(new ComponentSlot("prev-year", "上一年图标"));
        datePickerSlots.add(new ComponentSlot("next-year", "下一年图标"));

        List<ComponentExpose> datePickerExposes = new ArrayList<>();
        datePickerExposes.add(new ComponentExpose("focus", "使组件获取焦点", "Function() => void"));
        datePickerExposes.add(new ComponentExpose("blur", "使组件失去焦点", "Function() => void"));
        datePickerExposes.add(new ComponentExpose("handleOpen", "打开时间选择器弹窗", "Function() => void"));
        datePickerExposes.add(new ComponentExpose("handleClose", "关闭时间选择器弹窗", "Function() => void"));

        addComponent("el-date-picker", "日期选择器", "<el-date-picker v-model=\"value\" type=\"date\" placeholder=\"选择日期\"/>",
                datePickerAttributes, datePickerEvents, datePickerSlots, new ArrayList<>(), datePickerExposes);

// el-cascader 级联选择器
        List<ComponentAttribute> cascaderAttributes = new ArrayList<>();
        cascaderAttributes.add(new ComponentAttribute("v-model", "选中项绑定值", "array / string / number", "-"));
        cascaderAttributes.add(new ComponentAttribute("options", "可选的数据源", "array", "-"));
        cascaderAttributes.add(new ComponentAttribute("props", "配置选项，具体看下表", "object", "-"));
        cascaderAttributes.add(new ComponentAttribute("size", "尺寸", "enum,'large' | 'default' | 'small'", "-"));
        cascaderAttributes.add(new ComponentAttribute("placeholder", "占位文本", "string", "请选择"));
        cascaderAttributes.add(new ComponentAttribute("disabled", "是否禁用", "boolean", "false"));
        cascaderAttributes.add(new ComponentAttribute("clearable", "是否支持清空选项", "boolean", "false"));
        cascaderAttributes.add(new ComponentAttribute("filterable", "是否可搜索选项", "boolean", "false"));
        cascaderAttributes.add(new ComponentAttribute("filter-method", "自定义搜索逻辑", "function(node, keyword)", "-"));
        cascaderAttributes.add(new ComponentAttribute("debounce", "搜索关键词输入防抖延迟（毫秒）", "number", "300"));
        cascaderAttributes.add(new ComponentAttribute("before-filter", "筛选之前的钩子，参数为输入的值，若返回 false 或者返回 Promise 且被 reject，则停止筛选", "function(value)", "-"));
        cascaderAttributes.add(new ComponentAttribute("popper-class", "下拉菜单的类名", "string", "-"));
        cascaderAttributes.add(new ComponentAttribute("popper-append-to-body", "是否将下拉列表插入至 body 元素", "boolean", "true"));
        cascaderAttributes.add(new ComponentAttribute("expand-trigger", "次级选项的展开方式", "enum,'click' | 'hover'", "click"));
        cascaderAttributes.add(new ComponentAttribute("show-all-levels", "输入框中是否显示选中值的完整路径", "boolean", "true"));
        cascaderAttributes.add(new ComponentAttribute("check-strictly", "是否严格的遵守父子节点不互相关联", "boolean", "false"));
        cascaderAttributes.add(new ComponentAttribute("emit-path", "选中节点变化时是否返回由该节点所在的各级菜单的值所组成的数组", "boolean", "true"));
        cascaderAttributes.add(new ComponentAttribute("filter", "是否可筛选选项", "boolean", "false"));
        cascaderAttributes.add(new ComponentAttribute("manual", "是否支持手动输入搜索关键词", "boolean", "false"));
        cascaderAttributes.add(new ComponentAttribute("menu-class", "自定义子菜单的类名", "string", "-"));
        cascaderAttributes.add(new ComponentAttribute("max-collapse-ensure", "单列选择时最多展示的菜单节点数", "number", "1"));

        List<ComponentEvent> cascaderEvents = new ArrayList<>();
        cascaderEvents.add(new ComponentEvent("change", "选中值变化时触发", "Function(value: CascaderValue) => void"));
        cascaderEvents.add(new ComponentEvent("expand-change", "展开节点变化时触发", "Function(value: CascaderValue) => void"));
        cascaderEvents.add(new ComponentEvent("blur", "失去焦点时触发", "Function(event: FocusEvent) => void"));
        cascaderEvents.add(new ComponentEvent("focus", "获得焦点时触发", "Function(event: FocusEvent) => void"));
        cascaderEvents.add(new ComponentEvent("clear", "可清空的单选模式下用户点击清空按钮时触发", "Function() => void"));
        cascaderEvents.add(new ComponentEvent("visible-change", "下拉菜单出现/隐藏时触发", "Function(value: boolean) => void"));
        cascaderEvents.add(new ComponentEvent("remove-tag", "在多选模式下，移除Tag时触发", "Function(value: CascaderNode['valueByOption']) => void"));

        List<ComponentSlot> cascaderSlots = new ArrayList<>();
        cascaderSlots.add(new ComponentSlot("default", "自定义备选项的节点内容，分别为当前节点的 Node 对象和数据"));
        cascaderSlots.add(new ComponentSlot("empty", "无匹配选项时的内容"));
        cascaderSlots.add(new ComponentSlot("prefix", "输入框头部内容"));
        cascaderSlots.add(new ComponentSlot("suggestion-item", "搜索时自定义建议项内容"));
        cascaderSlots.add(new ComponentSlot("tag", "自定义tag样式"));
        cascaderSlots.add(new ComponentSlot("header", "下拉列表顶部的内容"));
        cascaderSlots.add(new ComponentSlot("footer", "下拉列表底部的内容"));

        List<ComponentExpose> cascaderExposes = new ArrayList<>();
        cascaderExposes.add(new ComponentExpose("getCheckedNodes", "获取一个当前选中节点的数组。(仅仅是传单) 是否只返回叶选中的节点，默认是 false", "Function(leafOnly: boolean) => CascaderNode[] | undefined"));
        cascaderExposes.add(new ComponentExpose("cascaderPanelRef", "cascader 面板的 ref", "ComputedRef<any>"));
        cascaderExposes.add(new ComponentExpose("togglePopperVisible", "切换 popper 可见状态", "Function(visible?: boolean) => void"));
        cascaderExposes.add(new ComponentExpose("contentRef", "cascader 内容的 ref", "ComputedRef<any>"));
        cascaderExposes.add(new ComponentExpose("presentText", "选中的内容文本", "ComputedRef<string>"));
        cascaderExposes.add(new ComponentExpose("focus", "使 input 获取焦点", "Function() => void"));
        cascaderExposes.add(new ComponentExpose("blur", "使 input 失去焦点", "Function() => void"));


        addComponent("el-cascader", "级联选择器", "<el-cascader v-model=\"value\" :options=\"options\"/>", cascaderAttributes, cascaderEvents, cascaderSlots, new ArrayList<>(), cascaderExposes);

        // el-cascader-panel
        List<ComponentAttribute> cascaderPanelAttributes = new ArrayList<>();
        cascaderPanelAttributes.add(new ComponentAttribute("v-model", "选中项绑定值", "string/number/array", "-"));
        cascaderPanelAttributes.add(new ComponentAttribute("options", "选项的数据源， value 和 label 可以通过 CascaderProps 自定义.", "CascaderOption[]", "-"));
        cascaderPanelAttributes.add(new ComponentAttribute("props", "配置选项, 请参阅下面 CascaderProps 表。", "CascaderProps", ""));

        List<ComponentEvent> cascaderPanelEvents = new ArrayList<>();
        cascaderPanelEvents.add(new ComponentEvent("change", "当选中节点变化时触发", "Function(value: CascaderValue | undefined) => void"));
        cascaderPanelEvents.add(new ComponentEvent("update:modelValue", "当绑定值变化时触发的事件", "Funuction(value: CascaderValue | undefined) => void"));
        cascaderPanelEvents.add(new ComponentEvent("close", "面板的关闭事件，提供给 Cascader 以便做更好的判断。", "Function() => void"));

        List<ComponentSlot> cascaderPanelSlots = new ArrayList<>();
        cascaderPanelSlots.add(new ComponentSlot("default", "下级节点的自定义内容，它们分别是当前节点对象和节点数据。"));
        cascaderPanelSlots.add(new ComponentSlot("empty", "没有数据时面板的内容。"));

        List<ComponentExpose> cascaderPanelExposes = new ArrayList<>();
        cascaderPanelExposes.add(new ComponentExpose("getCheckedNodes", "获取一个当前选中节点的数组。(仅仅是传单) 是否只返回叶选中的节点，默认是 false", "Function(leafOnly: boolean) => CascaderNode[] | undefined"));
        cascaderPanelExposes.add(new ComponentExpose("clearCheckedNodes", "清空选中的节点", "Function() => void"));

        addComponent("el-cascader-panel", "级联选择器面板", "<el-cascader-panel ref=\"test\" :options=\"myOptions\" @change=\"handNodeChange('test')\" v-model=\"myOptionsSelectedAreas\"\n" +
                ":props=\"{ multiple: true }\">", cascaderPanelAttributes, cascaderEvents, cascaderPanelSlots, new ArrayList<>(), cascaderPanelExposes);

// el-upload 上传
        List<ComponentAttribute> uploadAttributes = new ArrayList<>();
        uploadAttributes.add(new ComponentAttribute("action", "请求 URL", "string", "-"));
        uploadAttributes.add(new ComponentAttribute("headers", "设置请求的 header", "Headers | Record<string, any>", "-"));
        uploadAttributes.add(new ComponentAttribute("method", "上传的请求方法", "string", "post"));
        uploadAttributes.add(new ComponentAttribute("multiple", "是否支持多选文件", "boolean", "false"));
        uploadAttributes.add(new ComponentAttribute("data", "上传时附带的额外参数",
                "Record<string, any> | object Awaitable<Record<string, any>>/Function(rawFile: UploadRawFile) => Awaitable<Record<string, any>>", "-"));
        uploadAttributes.add(new ComponentAttribute("name", "上传的文件字段名", "string", "file"));
        uploadAttributes.add(new ComponentAttribute("with-credentials", "是否支持发送 cookie 凭证信息", "boolean", "false"));
        uploadAttributes.add(new ComponentAttribute("show-file-list", "是否显示已上传文件列表", "boolean", "true"));
        uploadAttributes.add(new ComponentAttribute("drag", "是否启用拖拽上传", "boolean", "false"));
        uploadAttributes.add(new ComponentAttribute("accept", "接受上传的文件类型（thumbnail-type 不支持）", "string", "-"));
        uploadAttributes.add(new ComponentAttribute("crossorigin", "原生属性 crossorigin", "enum '' | 'anonymous' | 'use-credentials'", ""));
        uploadAttributes.add(new ComponentAttribute("on-preview", "点击文件列表中已上传的文件时的钩子", "Function(uploadFile: UploadFile) => void", ""));
        uploadAttributes.add(new ComponentAttribute("on-success", "文件上传成功时的钩子",
                "Function(response: any, uploadFile: UploadFile, uploadFiles: UploadFiles) => void", "-"));
        uploadAttributes.add(new ComponentAttribute("on-progress", "文件上传时的钩子",
                "Function(evt: UploadProgressEvent, uploadFile: UploadFile, uploadFiles: UploadFiles) => void", "-"));
        uploadAttributes.add(new ComponentAttribute("on-change", "文件状态改变时的钩子，添加文件、上传成功和上传失败时都会被调用",
                "Function(uploadFile: UploadFile, uploadFiles: UploadFiles) => void", "-"));
        uploadAttributes.add(new ComponentAttribute("on-exceed", "当超出限制时，执行的钩子函数",
                "Function(files: File[], uploadFiles: UploadUserFile[]) => void", "-"));
        uploadAttributes.add(new ComponentAttribute("before-upload", "上传文件之前的钩子，参数为上传的文件， 若返回false或者返回 Promise 且被 reject，则停止上传。",
                "Function(rawFile: UploadRawFile) => Awaitable<void | undefined | null | boolean | File | Blob>", "-"));
        uploadAttributes.add(new ComponentAttribute("before-remove", "上传的文件和文件列表， 若返回 false 或者返回 Promise 且被 reject，则停止删除。",
                "Function(uploadFile: UploadFile, uploadFiles: UploadFiles) => Awaitable<boolean>", "-"));
        uploadAttributes.add(new ComponentAttribute("on-remove", "文件列表移除文件时的钩子",
                "Function(uploadFile: UploadFile, uploadFiles: UploadFiles) => void", "-"));
        uploadAttributes.add(new ComponentAttribute("auto-upload", "是否在选取文件后立即上传", "boolean", "true"));
        uploadAttributes.add(new ComponentAttribute("limit", "最大允许上传个数", "number", "-"));
        uploadAttributes.add(new ComponentAttribute("http-request", "覆盖默认的上传行为，可以自定义上传的实现",
                "Function(options: UploadRequestOptions) => XMLHttpRequest | Promise<unknown>", "-"));
        uploadAttributes.add(new ComponentAttribute("disabled", "是否禁用", "boolean", "false"));
        uploadAttributes.add(new ComponentAttribute("list-type", "文件列表的类型", "enum,'text' | 'picture' | 'picture-card'", "text"));
        uploadAttributes.add(new ComponentAttribute("file-list", "上传的文件列表", "UploadUserFile[]", "[]"));
        uploadAttributes.add(new ComponentAttribute("directory", "是否支持上传文件夹。 启用后，只能选择文件夹；选择文件夹后，文件夹内的文件将被扁平化处理。",
                "boolean", "false"));

        List<ComponentEvent> uploadEvents = new ArrayList<>();
//        uploadEvents.add(new ComponentEvent("change", "文件列表变化时触发", "(file, fileList)"));
//        uploadEvents.add(new ComponentEvent("success", "文件上传成功时触发", "(response, file, fileList)"));
//        uploadEvents.add(new ComponentEvent("error", "文件上传失败时触发", "(error, file, fileList)"));
//        uploadEvents.add(new ComponentEvent("progress", "文件上传时的进度", "(event, file, fileList)"));
//        uploadEvents.add(new ComponentEvent("exceed", "文件超出个数限制时触发", "(files, fileList)"));
//        uploadEvents.add(new ComponentEvent("preview", "点击文件列表中已上传的文件时触发", "(file)"));
//        uploadEvents.add(new ComponentEvent("remove", "删除文件列表中已上传的文件时触发", "(file, fileList)"));
//        uploadEvents.add(new ComponentEvent("update:file-list", "file-list 变化时触发", "(fileList)"));

        List<ComponentSlot> uploadSlots = new ArrayList<>();
        uploadSlots.add(new ComponentSlot("default", "自定义默认内容"));
        uploadSlots.add(new ComponentSlot("trigger", "触发文件选择框的内容"));
        uploadSlots.add(new ComponentSlot("tip", "提示说明文字"));
        uploadSlots.add(new ComponentSlot("file", "缩略图模板的内容"));

        List<ComponentExpose> uploadExposes = new ArrayList<>();
        uploadExposes.add(new ComponentExpose("abort", "取消上传请求。 当指定了文件时，中止相应的待上传文件；当未指定文件时，中止所有待上传文件。",
                "Function(file?: UploadFile) => void"));
        uploadExposes.add(new ComponentExpose("submit", "手动上传文件列表", "Function () => void"));
        uploadExposes.add(new ComponentExpose("clearFiles", "清空已上传的文件列表（该方法不支持在 before-upload 中调用）",
                "Function(status?: UploadStatus[]) => void"));
        uploadExposes.add(new ComponentExpose("handleStart", "手动选择文件", "Function(rawFile: UploadRawFile) => void"));
        uploadExposes.add(new ComponentExpose("handleRemove", "手动移除文件。 file 和rawFile 已被合并。 rawFile 将在 v2.2.0 中移除",
                "Function(file: UploadFile | UploadRawFile, rawFile?: UploadRawFile) => void"));

        addComponent("el-upload", "上传", "<el-upload action=\"/upload\" :auto-upload=\"false\">\n  <el-button>点击上传</el-button>\n</el-upload>",
                uploadAttributes, uploadEvents, uploadSlots, new ArrayList<>(), uploadExposes);

// el-container 布局容器
        List<ComponentAttribute> containerAttributes = new ArrayList<>();
        containerAttributes.add(new ComponentAttribute("direction", "子元素的排列方向", "enum,'horizontal' | 'vertical'", "vertical"));

        List<ComponentSlot> containerSlots = new ArrayList<>();
        containerSlots.add(new ComponentSlot("default", "自定义默认内容"));

        addComponent("el-container",
                "布局容器", "<el-container>\n  <el-header></el-header>\n <el-container>\n<el-aside></el-aside>\n <el-main></el-main>\n  </el-container>\n <el-footer></el-footer>\n</el-container>",
                containerAttributes, new ArrayList<>(), containerSlots);

// el-header 顶部
        List<ComponentAttribute> headerAttributes = new ArrayList<>();
        headerAttributes.add(new ComponentAttribute("height", "顶栏高度", "string", "60px"));

        List<ComponentSlot> headerSlots = new ArrayList<>();
        headerSlots.add(new ComponentSlot("default", "自定义默认内容"));

        addComponent("el-header", "顶部", "<el-header>顶部内容</el-header>", headerAttributes, new ArrayList<>(), headerSlots);

// el-aside 侧边栏
        List<ComponentAttribute> asideAttributes = new ArrayList<>();
        asideAttributes.add(new ComponentAttribute("width", "侧边栏宽度", "string", "200px"));

        List<ComponentSlot> asideSlots = new ArrayList<>();
        asideSlots.add(new ComponentSlot("default", "自定义默认内容"));

        addComponent("el-aside", "侧边栏", "<el-aside width=\"200px\">侧边栏内容</el-aside>", asideAttributes, new ArrayList<>(), asideSlots);

// el-main 主要内容
        List<ComponentSlot> mainSlots = new ArrayList<>();
        mainSlots.add(new ComponentSlot("default", "自定义默认内容"));
        addComponent("el-main", "主要内容", "<el-main>主体内容</el-main>", new ArrayList<>(), new ArrayList<>(), mainSlots);

// el-footer 底部
        List<ComponentAttribute> footerAttributes = new ArrayList<>();
        footerAttributes.add(new ComponentAttribute("height", "底栏高度", "string", "60px"));

        List<ComponentSlot> footerSlots = new ArrayList<>();
        footerSlots.add(new ComponentSlot("default", "自定义默认内容"));

        addComponent("el-footer", "底部", "<el-footer>底部内容</el-footer>", footerAttributes, new ArrayList<>(), footerSlots);

// el-row 行
        List<ComponentAttribute> rowAttributes = new ArrayList<>();
        rowAttributes.add(new ComponentAttribute("gutter", "栅格间隔", "number", "0"));
        rowAttributes.add(new ComponentAttribute("type", "布局模式，可选 flex，在现代浏览器有效", "string", "-"));
        rowAttributes.add(new ComponentAttribute("justify", "flex 布局下的水平排列方式", "enum,'start' | 'end' | 'center' | 'space-around' | 'space-between'", "start"));
        rowAttributes.add(new ComponentAttribute("align", "flex 布局下的垂直排列方式", "enum,'top' | 'middle' | 'bottom'", "top"));
        rowAttributes.add(new ComponentAttribute("tag", "自定义元素标签", "string", "div"));

        List<ComponentEvent> rowEvents = new ArrayList<>();
        rowEvents.add(new ComponentEvent("click", "点击 Row 时触发", "(event)"));

        List<ComponentSlot> rowSlots = new ArrayList<>();
        rowSlots.add(new ComponentSlot("default", "自定义默认内容"));

        addComponent("el-row", "行", "<el-row :gutter=\"20\">\n  <el-col :span=\"12\"></el-col>\n</el-row>", rowAttributes, rowEvents, rowSlots);

// el-col 列
        List<ComponentAttribute> colAttributes = new ArrayList<>();
        colAttributes.add(new ComponentAttribute("span", "栅格占据的列数", "number", "24"));
        colAttributes.add(new ComponentAttribute("offset", "栅格左侧的间隔格数", "number", "0"));
        colAttributes.add(new ComponentAttribute("push", "栅格向右移动格数", "number", "0"));
        colAttributes.add(new ComponentAttribute("pull", "栅格向左移动格数", "number", "0"));
        colAttributes.add(new ComponentAttribute("xs", "<768px 响应式栅格数或者栅格属性对象", "number / object", "-"));
        colAttributes.add(new ComponentAttribute("sm", "≥768px 响应式栅格数或者栅格属性对象", "number / object", "-"));
        colAttributes.add(new ComponentAttribute("md", "≥992px 响应式栅格数或者栅格属性对象", "number / object", "-"));
        colAttributes.add(new ComponentAttribute("lg", "≥1200px 响应式栅格数或者栅格属性对象", "number / object", "-"));
        colAttributes.add(new ComponentAttribute("xl", "≥1920px 响应式栅格数或者栅格属性对象", "number / object", "-"));
        colAttributes.add(new ComponentAttribute("tag", "自定义元素标签", "string", "div"));

        List<ComponentEvent> colEvents = new ArrayList<>();
        colEvents.add(new ComponentEvent("click", "点击 Col 时触发", "(event)"));

        List<ComponentSlot> colSlots = new ArrayList<>();
        colSlots.add(new ComponentSlot("default", "自定义默认内容"));
        addComponent("el-col", "列", "<el-col :span=\"12\"><div></div></el-col>", colAttributes, colEvents, colSlots);

// el-icon 图标

        List<ComponentAttribute> iconAttributes = new ArrayList<>();
        iconAttributes.add(new ComponentAttribute("color", "svg 的 fill 颜色", "string", "继承颜色"));
        iconAttributes.add(new ComponentAttribute("size", "SVG 图标的大小，size x size", "number/string", "继承字体大小"));

        List<ComponentSlot> iconSlots = new ArrayList<>();
        iconSlots.add(new ComponentSlot("default", "自定义默认内容"));

        addComponent("el-icon", "图标", "<el-icon><图标名/></el-icon>", iconAttributes, new ArrayList<>(), iconSlots);

// el-avatar 头像
        List<ComponentAttribute> avatarAttributes = new ArrayList<>();
        avatarAttributes.add(new ComponentAttribute("size", "头像的尺寸", "number / string / enum,'large' | 'default' | 'small'", "default"));
        avatarAttributes.add(new ComponentAttribute("src", "头像的图片源", "string", "-"));
        avatarAttributes.add(new ComponentAttribute("src-set", "原生 img 标签的 srcset 属性", "string", "-"));
        avatarAttributes.add(new ComponentAttribute("alt", "原生 img 标签的 alt 属性", "string", "-"));
        avatarAttributes.add(new ComponentAttribute("fit", "头像的填充模式", "enum,'fill' | 'contain' | 'cover' | 'none' | 'scale-down'", "cover"));
        avatarAttributes.add(new ComponentAttribute("icon", "头像的类型为图标时的图标组件", "string/component", "-"));
        avatarAttributes.add(new ComponentAttribute("loading", "头像为加载中状态", "boolean", "false"));
        avatarAttributes.add(new ComponentAttribute("error", "头像加载失败时触发 error 事件", "boolean", "false"));

        List<ComponentEvent> avatarEvents = new ArrayList<>();
        avatarEvents.add(new ComponentEvent("error", "图片加载失败时触发", "Function(e: Event) => void"));

        List<ComponentSlot> avatarSlots = new ArrayList<>();
        avatarSlots.add(new ComponentSlot("default", "自定义头像展示内容"));

        addComponent("el-avatar", "头像", "<el-avatar :size=\"60\">User</el-avatar>", avatarAttributes, avatarEvents, avatarSlots);

        //el-avatar-group

        List<ComponentAttribute> avatarGroupAttributes = new ArrayList<>();
        avatarGroupAttributes.add(new ComponentAttribute("size", "控制头像组中的头像大小", "number/enum, 'large' | 'default' | 'small'", "-"));
        avatarGroupAttributes.add(new ComponentAttribute("shape", "控制头像组中的头像形状", "enum, 'circle' | 'square'", "-"));
        avatarGroupAttributes.add(new ComponentAttribute("collapse-avatars", "是否折叠头像", "boolean", "false"));
        avatarGroupAttributes.add(new ComponentAttribute("collapse-avatars-tooltip", "是否在鼠标悬停折叠头像的文字时显示所有折叠头像。 若要使用此功能， collapse-avatars 必须为 true", "boolean", "false"));
        avatarGroupAttributes.add(new ComponentAttribute("max-collapse-avatars", "需要显示的头像的最大数量 若要使用此功能， collapse-avatars 必须为 true", "number", "1"));
        avatarGroupAttributes.add(new ComponentAttribute("effect", "tooltip 主题，内置了 dark / light 两种", "enum, 'dark' | 'light' /string", "light"));
        avatarGroupAttributes.add(new ComponentAttribute("placement", "tooltip 的位置",
                "enum, 'top' | 'top-start' | 'top-end' | 'bottom' | 'bottom-start' | 'bottom-end' | 'left' | 'left-start' | 'left-end' | 'right' | 'right-start' | 'right-end'", "top"));
        avatarGroupAttributes.add(new ComponentAttribute("popper-class", "tooltip 的自定义类名", "string", "-"));
        avatarGroupAttributes.add(new ComponentAttribute("popper-style", "tooltip 的自定义样式", "string/object", "-"));
        avatarGroupAttributes.add(new ComponentAttribute("collapse-class", "collapse-avatar 的自定义类名", "string", "-"));
        avatarGroupAttributes.add(new ComponentAttribute("collapse-style", "collapse-avatar 的自定义样式", "string / object", "-"));

        addComponent("el-avatar-group", "头像组", "<el-avatar-group></el-avatar-group>", avatarGroupAttributes);


// el-dropdown 下拉菜单
        List<ComponentAttribute> dropdownAttributes = new ArrayList<>();
        dropdownAttributes.add(new ComponentAttribute("type", "菜单按钮类型，同 Button 组件（仅在 split-button 为 true 时有效）",
                "enum, '' | 'default' | 'primary' | 'success' | 'warning' | 'info' | 'danger'", "-"));
        dropdownAttributes.add(new ComponentAttribute("size", "菜单尺寸，在 split-button 为 true 的情况下也对触发按钮生效", "enum,'large' | 'default' | 'small'", "default"));
        dropdownAttributes.add(new ComponentAttribute("button-props", "按钮组件的 props，参考 按钮属性", "object", "-"));
        dropdownAttributes.add(new ComponentAttribute("max-height", "菜单面板最大高度", "number/string", "-"));
        dropdownAttributes.add(new ComponentAttribute("split-button", "下拉触发元素是否为按钮组", "boolean", "false"));
        dropdownAttributes.add(new ComponentAttribute("disabled", "是否禁用", "boolean", "false"));
        dropdownAttributes.add(new ComponentAttribute("placement", "菜单弹出位置", "enum, 'top' | 'top-start' | 'top-end' | 'bottom' | 'bottom-start' | 'bottom-end'", "bottom"));
        dropdownAttributes.add(new ComponentAttribute("effect", "Tooltip 主题，内置了 dark / light 两种主题", "enum, 'dark' | 'light' / string", "light"));
        dropdownAttributes.add(new ComponentAttribute("trigger", "触发下拉菜单的方式", "enum,'hover' | 'click' | 'contextmenu'", "hover"));
        dropdownAttributes.add(new ComponentAttribute("trigger-keys", "指定键盘上哪些按键可以触发操作", "array, string[]", "-"));
        dropdownAttributes.add(new ComponentAttribute("virtual-triggering", "是否启用虚拟触发器", "boolean", "false"));
        dropdownAttributes.add(new ComponentAttribute("virtual-ref", "指示下拉框所依附的参考元素", "HTMLElement", "-"));
        dropdownAttributes.add(new ComponentAttribute("hide-on-click", "是否在点击菜单项后隐藏菜单", "boolean", "true"));
        dropdownAttributes.add(new ComponentAttribute("show-arrow", "tooltip 的内容是否有箭头", "boolean", "true"));
        dropdownAttributes.add(new ComponentAttribute("show-timeout", "展开下拉菜单的延迟（毫秒），trigger 为 hover 时才有效", "number", "150"));
        dropdownAttributes.add(new ComponentAttribute("hide-timeout", "离开后隐藏菜单的延迟（毫秒）", "number", "150"));
        dropdownAttributes.add(new ComponentAttribute("role", "下拉菜单的 ARIA 属性。 根据具体场景，您可能想要将此更改为“navigation",
                "enum, 'dialog' | 'grid' | 'group' | 'listbox' | 'menu' | 'navigation' | 'tooltip' | 'tree'", "menu"));

        dropdownAttributes.add(new ComponentAttribute("tabindex", "Dropdown 组件的 tabindex", "number", "0"));
        dropdownAttributes.add(new ComponentAttribute("popper-class", "自定义浮层类名", "string / object", "-"));
        dropdownAttributes.add(new ComponentAttribute("popper-style", "自定义浮层类名", "string / object", "-"));
        dropdownAttributes.add(new ComponentAttribute("popper-options", "popper.js 参数", "object", "{modifiers: [{name: 'computeStyles',options: {gpuAcceleration: false}}]}"));
        dropdownAttributes.add(new ComponentAttribute("teleported", "是否将下拉列表插入至 body 元素", "boolean", "true"));
        dropdownAttributes.add(new ComponentAttribute("append-to", "dropdown 的内容将挂载到哪一个元素上", "CSSSelector / HTMLElement", "-"));
        dropdownAttributes.add(new ComponentAttribute("persistent", "当下拉菜单处于非活动状态且 persistent 为 false 时，下拉菜单将被销毁", "boolean", "true"));


        List<ComponentEvent> dropdownEvents = new ArrayList<>();
        dropdownEvents.add(new ComponentEvent("click", "点击下拉触发元素时触发", "Function, (e: MouseEvent) => void"));
        dropdownEvents.add(new ComponentEvent("command", "点击菜单项时触发", "Function, (...args: any[]) => void"));
        dropdownEvents.add(new ComponentEvent("visible-change", "下拉菜单出现/隐藏时触发", "Function, (val: boolean) => void"));

        List<ComponentSlot> dropdownSlots = new ArrayList<>();
        dropdownSlots.add(new ComponentSlot("default", "下拉菜单的内容。 注意：必须是有效的 html DOM 元素（例如 <span>、<button> 等）或 el-component，以附加监听触发器"));
        dropdownSlots.add(new ComponentSlot("dropdown", "下拉列表，通常是 <el-dropdown-menu> 组件"));

        List<ComponentExpose> dropdownExposes = new ArrayList<>();
        dropdownExposes.add(new ComponentExpose("handleOpen", "打开下拉菜单", "Function, () => void"));
        dropdownExposes.add(new ComponentExpose("handleClose", "关闭下拉菜单", "Function, () => void"));

        addComponent("el-dropdown",
                "下拉菜单", "<el-dropdown>\n  <span>菜单</span>\n  <template #dropdown>\n<el-dropdown-menu>\n<el-dropdown-item>操作1</el-dropdown-item>\n</el-dropdown-menu>\n </template>\n</el-dropdown>",
                dropdownAttributes, dropdownEvents, dropdownSlots, new ArrayList<>(), dropdownExposes);

// el-dropdown-menu 下拉菜单项容器

        List<ComponentSlot> dropdownMenuSlots = new ArrayList<>();
        dropdownMenuSlots.add(new ComponentSlot("default", "下拉菜单的内容"));

        addComponent("el-dropdown-menu", "下拉菜单项容器", "<el-dropdown-menu>\n  <el-dropdown-item>操作</el-dropdown-item>\n</el-dropdown-menu>", new ArrayList<>(), new ArrayList<>(), dropdownMenuSlots);

// el-dropdown-item 菜单项
        List<ComponentAttribute> dropdownItemAttributes = new ArrayList<>();
        dropdownItemAttributes.add(new ComponentAttribute("command", "命令回调参数，用于区分被点击的菜单项", "string / number / object", "-"));
        dropdownItemAttributes.add(new ComponentAttribute("disabled", "是否禁用", "boolean", "false"));
        dropdownItemAttributes.add(new ComponentAttribute("divided", "是否有分割线", "boolean", "false"));
        dropdownItemAttributes.add(new ComponentAttribute("icon", "菜单项图标", "string/component", "-"));

        List<ComponentEvent> dropdownItemEvents = new ArrayList<>();
        dropdownItemEvents.add(new ComponentEvent("click", "点击菜单项时触发", "Function, (event) => void"));

        List<ComponentSlot> dropdownItemSlots = new ArrayList<>();
        dropdownItemSlots.add(new ComponentSlot("default", "自定义Dropdown-Item内容"));
        dropdownItemSlots.add(new ComponentSlot("icon", "自定义图标，它将覆盖图标prop"));

        addComponent("el-dropdown-item", "菜单项", "<el-dropdown-item>操作</el-dropdown-item>", dropdownItemAttributes, dropdownItemEvents, dropdownItemSlots);

// el-card 卡片
        List<ComponentAttribute> cardAttributes = new ArrayList<>();

        cardAttributes.add(new ComponentAttribute("header", "卡片标题，也可通过具名 slot 传入", "string", "-"));
        cardAttributes.add(new ComponentAttribute("footer", "卡片页脚。 你既可以通过设置 footer 来修改卡片底部内容，也可以通过 slot#footer 传入 DOM 节点", "string", "-"));
        cardAttributes.add(new ComponentAttribute("body-style", "body 的自定义样式", "object, CSSProperties", "{}"));
        cardAttributes.add(new ComponentAttribute("header-class", "card header 的自定义类名", "string", "-"));
        cardAttributes.add(new ComponentAttribute("body-class", "body 的自定义类名", "string", "-"));
        cardAttributes.add(new ComponentAttribute("footer-class", "footer 的自定义类名", "string", "-"));
        cardAttributes.add(new ComponentAttribute("shadow", "卡片阴影类型", "enum,'always' | 'hover' | 'never'", "always"));

        List<ComponentEvent> cardEvents = new ArrayList<>();
        cardEvents.add(new ComponentEvent("click", "点击卡片时触发", "Funciton, (event)"));

        List<ComponentSlot> cardSlots = new ArrayList<>();
        cardSlots.add(new ComponentSlot("default", "自定义默认内容"));
        cardSlots.add(new ComponentSlot("header", "卡片标题内容"));
        cardSlots.add(new ComponentSlot("footer", "卡片页脚内容"));

        addComponent("el-card", "卡片", "<el-card>\n  <div>卡片内容</div>\n</el-card>", cardAttributes, cardEvents, cardSlots);

// el-timeline 时间线

        List<ComponentAttribute> timelineAttributes = new ArrayList<>();
        timelineAttributes.add(new ComponentAttribute("reverse", "是否逆序排序", "boolean", "false"));
        timelineAttributes.add(new ComponentAttribute("mode", "时间线与内容的相对位置", "enum, 'start' | 'alternate' | 'alternate-reverse' | 'end'", "start"));

        List<ComponentSlot> timelineSlots = new ArrayList<>();
        timelineSlots.add(new ComponentSlot("default", "timeline 组件的自定义默认内容"));

        addComponent("el-timeline", "时间线", "<el-timeline>\n  <el-timeline-item timestamp=\"2024-01-01\">内容</el-timeline-item>\n</el-timeline>", timelineAttributes, new ArrayList<>(), timelineSlots);

// el-timeline-item 时间线项
        List<ComponentAttribute> timelineItemAttributes = new ArrayList<>();
        timelineItemAttributes.add(new ComponentAttribute("timestamp", "时间戳", "string/number/Date", "-"));
        timelineItemAttributes.add(new ComponentAttribute("hide-timestamp", "是否隐藏时间戳", "boolean", "false"));
        timelineItemAttributes.add(new ComponentAttribute("center", "是否垂直居中", "boolean", "false"));
        timelineItemAttributes.add(new ComponentAttribute("placement", "时间戳位置", "enum,'top' | 'bottom'", "bottom"));
        timelineItemAttributes.add(new ComponentAttribute("type", "节点类型", "enum,'primary' | 'success' | 'warning' | 'danger' | 'info'", "-"));
        timelineItemAttributes.add(new ComponentAttribute("color", "节点颜色", "string", "-"));
        timelineItemAttributes.add(new ComponentAttribute("hollow", "是否为空心圆点", "boolean", "false"));
        timelineItemAttributes.add(new ComponentAttribute("size", "节点尺寸", "enum,'normal' | 'large'", "normal"));
        timelineItemAttributes.add(new ComponentAttribute("icon", "节点图标", "string/component", "-"));
        timelineItemAttributes.add(new ComponentAttribute("hollow", "是否空心点", "boolean", "false"));

        List<ComponentEvent> timelineItemEvents = new ArrayList<>();
        timelineItemEvents.add(new ComponentEvent("click", "点击时间线节点时触发", "Function, (event) => void"));

        List<ComponentSlot> timelineItemSlots = new ArrayList<>();
        timelineItemSlots.add(new ComponentSlot("default", "timeline 组件的自定义默认内容"));
        timelineItemSlots.add(new ComponentSlot("dot", "为时间线项目自定义已定义的节点"));

        addComponent("el-timeline-item", "时间线项", "<el-timeline-item timestamp=\"时间\" placement=\"top\">内容</el-timeline-item>", timelineItemAttributes, timelineItemEvents, timelineItemSlots);

// el-empty 空状态
        List<ComponentAttribute> emptyAttributes = new ArrayList<>();
        emptyAttributes.add(new ComponentAttribute("image", "图片地址", "string", "-"));
        emptyAttributes.add(new ComponentAttribute("description", "描述文本", "string", "-"));
        emptyAttributes.add(new ComponentAttribute("image-size", "图片大小（宽度）", "number", "-"));

        List<ComponentEvent> emptyEvents = new ArrayList<>();
        emptyEvents.add(new ComponentEvent("click", "点击 Empty 组件时触发", "Function, (event) => void"));

        List<ComponentSlot> emptySlots = new ArrayList<>();
        emptySlots.add(new ComponentSlot("default", "作为底部内容的内容"));
        emptySlots.add(new ComponentSlot("image", "作为图像的内容"));
        emptySlots.add(new ComponentSlot("description", "作为描述的内容"));

        addComponent("el-empty", "空状态", "<el-empty description=\"暂无数据\"/>", emptyAttributes, emptyEvents, emptySlots);

// el-divider 分割线
        List<ComponentAttribute> dividerAttributes = new ArrayList<>();
        dividerAttributes.add(new ComponentAttribute("direction", "分割线方向", "enum,'horizontal' | 'vertical'", "horizontal"));
        dividerAttributes.add(new ComponentAttribute("content-position", "分割线内容位置", "enum,'left' | 'center' | 'right'", "center"));
        dividerAttributes.add(new ComponentAttribute("border-style", "分割线样式", "string", "solid"));

        List<ComponentEvent> dividerEvents = new ArrayList<>();
        dividerEvents.add(new ComponentEvent("click", "点击分割线时触发", "Function, (event) => void"));

        List<ComponentSlot> dividerSlots = new ArrayList<>();
        dividerSlots.add(new ComponentSlot("default", "设置分割线文案的位置"));

        addComponent("el-divider", "分割线", "<el-divider>文字</el-divider>", dividerAttributes, dividerEvents, dividerSlots);

// el-skeleton 骨架屏
        List<ComponentAttribute> skeletonAttributes = new ArrayList<>();
        skeletonAttributes.add(new ComponentAttribute("animated", "是否使用动画", "boolean", "false"));
        selectAttributes.add(new ComponentAttribute("count", "渲染多少个 template, 建议使用尽可能小的数字", "number", "1"));
        skeletonAttributes.add(new ComponentAttribute("loading", "是否显示骨架屏", "boolean", "true"));
        skeletonAttributes.add(new ComponentAttribute("rows", "骨架屏段落行数", "number", "3"));
        skeletonAttributes.add(new ComponentAttribute("throttle", "渲染节流（毫秒）", "number", "0"));

        List<ComponentSlot> skeletonSlots = new ArrayList<>();
        skeletonSlots.add(new ComponentSlot("default", "真正渲染的DOM"));
        skeletonSlots.add(new ComponentSlot("template", "渲染 skeleton 模板的内容"));

        addComponent("el-skeleton", "骨架屏", "<el-skeleton :rows=\"3\"/>", skeletonAttributes, new ArrayList<>(), skeletonSlots);

// el-skeleton-item 骨架屏项
        List<ComponentAttribute> skeletonItemAttributes = new ArrayList<>();
        skeletonItemAttributes.add(new ComponentAttribute("variant", "骨架屏元素类型", "enum,'text' | 'circular' | 'rect' | 'h1' | 'h3' | 'caption' | 'image' | 'button'", "text"));

        addComponent("el-skeleton-item", "骨架屏项", "<el-skeleton-item variant=\"image\"/>", skeletonItemAttributes, new ArrayList<>(), new ArrayList<>());

// el-result 结果页
        List<ComponentAttribute> resultAttributes = new ArrayList<>();
        resultAttributes.add(new ComponentAttribute("icon", "图标类型", "enum,'success' | 'warning' | 'info' | 'error'", "info"));
        resultAttributes.add(new ComponentAttribute("title", "标题", "string", "-"));
        resultAttributes.add(new ComponentAttribute("sub-title", "副标题", "string", "-"));

        List<ComponentEvent> resultEvents = new ArrayList<>();
        resultEvents.add(new ComponentEvent("click", "点击 Result 组件时触发", "Function, (event) => void"));

        List<ComponentSlot> resultSlots = new ArrayList<>();
        resultSlots.add(new ComponentSlot("icon", "icon 内容"));
        resultSlots.add(new ComponentSlot("title", "result title 的内容"));
        resultSlots.add(new ComponentSlot("sub-title", "sub title 的内容"));
        resultSlots.add(new ComponentSlot("extra", "内容额外区域的内容"));

        addComponent("el-result",
                "结果页", "<el-result icon=\"success\" title=\"title\" sub-title=\"sub-title\">\n<template #extra>\n <el-button type=\"primary\">返回</el-button>\n </template>\n</el-result>",
                resultAttributes, resultEvents, resultSlots);

// el-statistic 统计
        List<ComponentAttribute> statisticAttributes = new ArrayList<>();
        statisticAttributes.add(new ComponentAttribute("value", "数字内容", "number", "-"));
        statisticAttributes.add(new ComponentAttribute("decimal-separator", "小数点分隔符", "string", "."));
        statisticAttributes.add(new ComponentAttribute("formatter", "自定义数字格式化", "Function, (value: number) => string | number", "-"));
        statisticAttributes.add(new ComponentAttribute("group-separator", "千分位分隔符", "string", ","));
        statisticAttributes.add(new ComponentAttribute("precision", "数字精度", "number", "0"));
        statisticAttributes.add(new ComponentAttribute("prefix", "数字前缀", "string", "-"));
        statisticAttributes.add(new ComponentAttribute("suffix", "数字后缀", "string", "-"));
        statisticAttributes.add(new ComponentAttribute("title", "数字标题", "string", "-"));
        statisticAttributes.add(new ComponentAttribute("value-style", "数字样式", "string / object, CSSProperties | CSSProperties[] | string[]", "-"));

        // 待验证属性
        statisticAttributes.add(new ComponentAttribute("loading", "数字是否加载中", "boolean", "false"));
        statisticAttributes.add(new ComponentAttribute("count-up", "是否启动数字滚动动画", "boolean", "false"));
        statisticAttributes.add(new ComponentAttribute("count-up-duration", "数字滚动动画时长（秒）", "number", "2"));
        statisticAttributes.add(new ComponentAttribute("count-up-start-val", "数字滚动动画起始值", "number", "0"));
        statisticAttributes.add(new ComponentAttribute("count-up-decimal", "数字滚动动画小数位数", "number", "0"));
        statisticAttributes.add(new ComponentAttribute("count-up-decimals", "数字滚动动画小数位数（同 count-up-decimal）", "number", "0"));
        statisticAttributes.add(new ComponentAttribute("count-up-options", "数字滚动动画配置项（参考 CountUp.js）", "object", "-"));

        List<ComponentEvent> statisticEvents = new ArrayList<>();
        statisticEvents.add(new ComponentEvent("click", "点击 Statistic 时触发", "Funciton, (event) => void"));

        List<ComponentSlot> statisticSlots = new ArrayList<>();
        statisticSlots.add(new ComponentSlot("prefix", "数字区之前"));
        statisticSlots.add(new ComponentSlot("suffix", "数字区之后"));
        statisticSlots.add(new ComponentSlot("title", "数字标题"));

        List<ComponentExpose> statisticExposes = new ArrayList<>();
        statisticExposes.add(new ComponentExpose("displayValue", "当前显示值", "object, Ref<string | number>"));

        addComponent("el-statistic", "统计", "<el-statistic title=\"总销售额\" :value=\"1000\"/>", statisticAttributes, statisticEvents, statisticSlots, new ArrayList<>(), statisticExposes);

// el-descriptions 描述列表
        List<ComponentAttribute> descriptionsAttributes = new ArrayList<>();
        descriptionsAttributes.add(new ComponentAttribute("column", "一行展示多少列", "number", "3"));
        descriptionsAttributes.add(new ComponentAttribute("border", "是否带有边框", "boolean", "false"));
        descriptionsAttributes.add(new ComponentAttribute("direction", "排列方向", "enum,'horizontal' | 'vertical'", "horizontal"));
        descriptionsAttributes.add(new ComponentAttribute("size", "列表的尺寸", "enum,'large' | 'default' | 'small'", "-"));
        descriptionsAttributes.add(new ComponentAttribute("title", "标题文本", "string", "-"));
        descriptionsAttributes.add(new ComponentAttribute("extra", "操作区域的文本", "string", "-"));
        descriptionsAttributes.add(new ComponentAttribute("label-width", "标签的宽度", "string/number", "-"));
        // 待验证属性
        descriptionsAttributes.add(new ComponentAttribute("column-spacing", "列之间的间距", "number", "-"));
        descriptionsAttributes.add(new ComponentAttribute("label-class-name", "标签的类名", "string", "-"));
        descriptionsAttributes.add(new ComponentAttribute("content-class-name", "内容的类名", "string", "-"));
        descriptionsAttributes.add(new ComponentAttribute("colon", "是否显示冒号", "boolean", "true"));
        descriptionsAttributes.add(new ComponentAttribute("loading", "是否显示加载中", "boolean", "false"));


        List<ComponentEvent> descriptionsEvents = new ArrayList<>();
        descriptionsEvents.add(new ComponentEvent("click", "点击 Descriptions 时触发", "Function, (event) => void"));

        List<ComponentSlot> descriptionsSlots = new ArrayList<>();
        descriptionsSlots.add(new ComponentSlot("default", "自定义默认内容"));
        descriptionsSlots.add(new ComponentSlot("title", "自定义标题，显示在左上方"));
        descriptionsSlots.add(new ComponentSlot("extra", "自定义操作区，显示在右上方"));

        addComponent("el-descriptions", "描述列表", "<el-descriptions title=\"用户信息\" :column=\"2\" border>\n  <el-descriptions-item label=\"用户名\">kooriookami</el-descriptions-item>\n</el-descriptions>",
                descriptionsAttributes, descriptionsEvents, descriptionsSlots);

// el-descriptions-item 描述项
        List<ComponentAttribute> descriptionsItemAttributes = new ArrayList<>();

        descriptionsItemAttributes.add(new ComponentAttribute("label", "标签文本", "string", "-"));
        descriptionsItemAttributes.add(new ComponentAttribute("span", "列的数量", "number", "1"));
        descriptionsItemAttributes.add(new ComponentAttribute("rowspan", "单元格应该跨越的行数", "number", "1"));
        descriptionsItemAttributes.add(new ComponentAttribute("width", "列的宽度", "string/number", "-"));
        descriptionsItemAttributes.add(new ComponentAttribute("min-width", "列的最小宽度", "string/number", "-"));
        descriptionsItemAttributes.add(new ComponentAttribute("label-width", "列标签宽，如果未设置，它将与列宽度相同。 比 Descriptions 的 label-width 优先级高", "string/number", "-"));
        descriptionsItemAttributes.add(new ComponentAttribute("align", "列内容的对齐方式", "enum,'left' | 'center' | 'right'", "-"));
        descriptionsItemAttributes.add(new ComponentAttribute("label-align", "标签内容的对齐方式", "enum,'left' | 'center' | 'right'", "-"));
        descriptionsItemAttributes.add(new ComponentAttribute("class-name", "列的自定义类名", "string", "-"));
        descriptionsItemAttributes.add(new ComponentAttribute("label-class-name", "column label custom class name", "string", "-"));
        // 待验证属性
        descriptionsItemAttributes.add(new ComponentAttribute("content-class-name", "内容区的自定义类名", "string", "-"));

        List<ComponentSlot> descriptionsItemSlots = new ArrayList<>();
        descriptionsItemSlots.add(new ComponentSlot("default", "自定义默认内容"));
        descriptionsItemSlots.add(new ComponentSlot("label", "自定义标签"));

        addComponent("el-descriptions-item", "描述项", "<el-descriptions-item label=\"用户名\">kooriookami</el-descriptions-item>", descriptionsItemAttributes, new ArrayList<>(), descriptionsItemSlots);

// el-calendar 日历
        List<ComponentAttribute> calendarAttributes = new ArrayList<>();
        calendarAttributes.add(new ComponentAttribute("v-model", "绑定的日期值", "Date", "-"));
        calendarAttributes.add(new ComponentAttribute("range", "时间范围，包括开始和结束日期", "array<Date>", "-"));
        calendarAttributes.add(new ComponentAttribute("controller-type", "日历头部的控制器类型", "enum, 'button' | 'select'", "button"));
        calendarAttributes.add(new ComponentAttribute("formatter", "当 controller-type 为“select”时的格式标签", "Function, (value: number, type: 'year' | 'month') => string | number", "-"));
        // 待验证属性
        calendarAttributes.add(new ComponentAttribute("first-day-of-week", "每周的第一天是周几（1-7）", "number", "1"));
        calendarAttributes.add(new ComponentAttribute("disabled-date", "禁用日期函数", "function(Date)", "-"));

        List<ComponentEvent> calendarEvents = new ArrayList<>();
        calendarEvents.add(new ComponentEvent("date-change", "日期变化时触发", "(val)"));

        List<ComponentSlot> calendarSlots = new ArrayList<>();
        calendarSlots.add(new ComponentSlot("date-cell", "type 表示该日期的所属月份，可选值有 prev-month、current-month 和 next-month；isSelected 标明该日期是否被选中；day 是格式化的日期，格式为 yyyy-MM-dd；date 是单元格的日期"));
        calendarSlots.add(new ComponentSlot("header", "卡片标题内容"));

        List<ComponentExpose> calendarExposes = new ArrayList<>();
        calendarExposes.add(new ComponentExpose("selectedDay", "当前已选日期", "object, ComputedRef<Dayjs | undefined>"));
        calendarExposes.add(new ComponentExpose("pickDay", "选择一个具体日期", "Function, (day: dayjs.Dayjs) => void"));
        calendarExposes.add(new ComponentExpose("selectDate", "选择日期", "Function, (type: CalendarDateType) => void"));
        calendarExposes.add(new ComponentExpose("calculateValidatedDateRange", "根据开始与结束日期计算验证日期范围", "Function, (startDayjs: dayjs.Dayjs, endDayjs: dayjs.Dayjs) => [dayjs.Dayjs, dayjs.Dayjs][]"));
        addComponent("el-calendar", "日历", "<el-calendar v-model=\"value\"/>", calendarAttributes, calendarEvents, calendarSlots);

// el-backtop 回到顶部
        List<ComponentAttribute> backtopAttributes = new ArrayList<>();
        backtopAttributes.add(new ComponentAttribute("target", "触发滚动的对象", "string", "-"));
        backtopAttributes.add(new ComponentAttribute("visibility-height", "滚动高度达到此参数值才显示 Backtop", "number", "200"));
        backtopAttributes.add(new ComponentAttribute("right", "控制其显示位置，距离页面右边距", "number", "40"));
        backtopAttributes.add(new ComponentAttribute("bottom", "控制其显示位置，距离页面底部距离", "number", "40"));
        backtopAttributes.add(new ComponentAttribute("on-click", "点击按钮时触发的事件", "function", "-"));
        backtopAttributes.add(new ComponentAttribute("smooth", "是否使用平滑滚动", "boolean", "false"));

        List<ComponentEvent> backtopEvents = new ArrayList<>();
        backtopEvents.add(new ComponentEvent("click", "点击按钮时触发", "Function, (evt: MouseEvent) => void"));

        List<ComponentSlot> backtopSlots = new ArrayList<>();
        backtopSlots.add(new ComponentSlot("default", "自定义默认内容"));

        addComponent("el-backtop", "回到顶部", "<el-backtop :right=\"100\" :bottom=\"100\"/>", backtopAttributes, backtopEvents, backtopSlots);

// el-infinite-scroll 无限滚动
        List<ComponentAttribute> infiniteScrollAttributes = new ArrayList<>();
        infiniteScrollAttributes.add(new ComponentAttribute("v-infinite-scroll", "滚动到底部时执行的函数", "function", "-"));
        infiniteScrollAttributes.add(new ComponentAttribute("disabled", "是否禁用无限滚动", "boolean", "false"));
        infiniteScrollAttributes.add(new ComponentAttribute("distance", "触发加载的距离阈值（像素）", "number", "0"));
        infiniteScrollAttributes.add(new ComponentAttribute("interval", "节流间隔时间（毫秒）", "number", "200"));
        infiniteScrollAttributes.add(new ComponentAttribute("immediate", "是否在初始化时立即执行加载", "boolean", "true"));

        List<ComponentDirective> infiniteScrollDirectives = new ArrayList<>();
        infiniteScrollDirectives.add(new ComponentDirective("v-infinite-scroll", "滚动到底部时，加载更多数据", "Function", "-"));
        infiniteScrollDirectives.add(new ComponentDirective("infinite-scroll-disabled", "是否禁用", "boolean", "false"));
        infiniteScrollDirectives.add(new ComponentDirective("infinite-scroll-delay", "节流时延，单位为ms", "number", "200"));
        infiniteScrollDirectives.add(new ComponentDirective("infinite-scroll-distance", "触发加载的距离阈值，单位为px", "number", "0"));
        infiniteScrollDirectives.add(new ComponentDirective("infinite-scroll-immediate", "是否立即执行加载方法，以防初始状态下内容无法撑满容器。", "boolean", "true"));

        addComponent("el-infinite-scroll", "无限滚动", "<div v-infinite-scroll=\"load\">内容</div>", infiniteScrollAttributes, new ArrayList<>(), new ArrayList<>(), infiniteScrollDirectives);
    }

    private static void addComponent(String tag, String name, String template, List<ComponentAttribute> attrs, List<ComponentEvent> events, List<ComponentSlot> slots, List<ComponentDirective> directives, List<ComponentExpose> exposes) {
        COMPONENTS.put(tag, new ComponentInfo(tag, name, template, attrs, events, slots, directives, exposes));
    }


    private static void addComponent(String tag, String name, String template, List<ComponentAttribute> attrs, List<ComponentEvent> events, List<ComponentSlot> slots, List<ComponentDirective> directives) {
        COMPONENTS.put(tag, new ComponentInfo(tag, name, template, attrs, events, slots, directives));
    }

    private static void addComponent(String tag, String name, String template, List<ComponentAttribute> attrs, List<ComponentEvent> events, List<ComponentSlot> slots) {
        COMPONENTS.put(tag, new ComponentInfo(tag, name, template, attrs, events, slots));
    }

    private static void addComponent(String tag, String name, String template, List<ComponentAttribute> attrs) {
        COMPONENTS.put(tag, new ComponentInfo(tag, name, template, attrs, new ArrayList<>(), new ArrayList<>()));
    }

    private static void addComponent(String tag, String name, List<ComponentAttribute> attrs, List<ComponentEvent> events) {
        COMPONENTS.put(tag, new ComponentInfo(tag, name, "", attrs, events, new ArrayList<>()));
    }

    private static void addComponent(String tag, String name, String template) {
        COMPONENTS.put(tag, new ComponentInfo(tag, name, template, new ArrayList<>(), new ArrayList<>(), new ArrayList<>()));
    }

    public static class ComponentInfo {
        public String tag;
        public String name;
        public String template;
        public List<ComponentAttribute> attrs;
        public List<ComponentEvent> events;
        public List<ComponentSlot> slots;
        public List<ComponentDirective> directives;
        public List<ComponentExpose> exposes;

        public ComponentInfo(String tag, String name, String template, List<ComponentAttribute> attrs, List<ComponentEvent> events, List<ComponentSlot> slots, List<ComponentDirective> directives, List<ComponentExpose> exposes) {
            this.tag = tag;
            this.name = name;
            this.attrs = attrs;
            this.events = events;
            this.template = template;
            this.slots = slots;
            this.exposes = exposes;
            this.directives = directives;
        }

        public ComponentInfo(String tag, String name, String template, List<ComponentAttribute> attrs, List<ComponentEvent> events, List<ComponentSlot> slots, List<ComponentDirective> directives) {
            this.tag = tag;
            this.name = name;
            this.attrs = attrs;
            this.events = events;
            this.template = template;
            this.slots = slots;
            this.directives = directives;
        }

        public ComponentInfo(String tag, String name, String template, List<ComponentAttribute> attrs, List<ComponentEvent> events, List<ComponentSlot> slots) {
            this.tag = tag;
            this.name = name;
            this.attrs = attrs;
            this.events = events;
            this.template = template;
            this.slots = slots;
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

        public ComponentSlot(String name, String description) {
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

    // 指令
    public static class ComponentDirective {
        public String name;
        public String description;
        public String type;
        public String defaultValue;

        public ComponentDirective(String name, String description, String type, String defaultValue) {
            this.name = name;
            this.description = description;
            this.type = type;
            this.defaultValue = defaultValue;
        }
    }

    // 暴露方法
    public static class ComponentExpose {
        public String name;
        public String description;
        public String type;

        public ComponentExpose(String name, String description, String type) {
            this.name = name;
            this.description = description;
            this.type = type;
        }
    }
}
