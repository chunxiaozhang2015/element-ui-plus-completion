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


        addComponent("el-button", "按钮", "<el-button>按钮文字</el-button>",
                Arrays.asList("type", "size", "disabled", "loading", "icon", "plain", "round", "circle", "autofocus", "native-type", "block"),
                Arrays.asList("click", "focus", "blur"));


        addComponent("el-input", "输入框", "<el-input v-model=\"input\" placeholder=\"请输入内容\"></el-input>",
                Arrays.asList("v-model", "type", "placeholder", "disabled", "clearable", "show-password", "maxlength", "prefix-icon", "suffix-icon", "rows", "autosize", "autocomplete", "name", "readonly", "max", "min", "step", "resize", "label", "style", "class"),
                Arrays.asList("focus", "blur", "change", "input", "clear"));

        addComponent("el-select", "选择器", "<el-select v-model=\"value\" placeholder=\"请选择\">\n  <el-option label=\"选项1\" value=\"1\"/>\n</el-select>",
                Arrays.asList("v-model", "placeholder", "disabled", "multiple", "filterable", "clearable", "collapse-tags", "multiple-limit", "autocomplete", "automatic-dropdown", "filter-method", "remote", "remote-method", "loading", "loading-text", "no-match-text", "no-data-text", "popper-class", "popper-append-to-body", "popper-width"),
                Arrays.asList("change", "visible-change", "remove-tag", "clear", "focus", "blur"));

        addComponent("el-option", "选择器选项", "<el-option label=\"标签\" value=\"值\"/>",
                Arrays.asList("label", "value", "disabled"));

        addComponent("el-radio", "单选框", "<el-radio v-model=\"radio\" label=\"1\">备选项</el-radio>",
                Arrays.asList("v-model", "label", "disabled", "border", "size"),
                Arrays.asList("change"));

        addComponent("el-checkbox", "复选框", "<el-checkbox v-model=\"checked\">备选项</el-checkbox>",
                Arrays.asList("v-model", "label", "indeterminate", "disabled", "checked", "border", "size", "true-label", "false-label"),
                Arrays.asList("change"));

        addComponent("el-table", "表格", "<el-table :data=\"tableData\">\n  <el-table-column prop=\"name\" label=\"名称\"/>\n</el-table>",
                Arrays.asList("data", "stripe", "border", "height", "max-height", "fit", "show-header", "highlight-current-row", "current-row-key", "row-class-name", "row-style", "cell-style", "header-row-style", "header-cell-style", "default-expand-all", "expand-row-keys", "default-sort", "tooltip-effect", "show-summary", "sum-text", "summary-method", "span-method", "empty-text", "indent", "lazy", "load"),
                Arrays.asList("select", "select-all", "selection-change", "cell-mouse-enter", "cell-mouse-leave", "cell-click", "cell-dblclick", "row-click", "row-dblclick", "header-click", "header-contextmenu", "sort-change", "filter-change", "current-change", "header-dragend", "expand-change"));

        addComponent("el-table-column", "表格列", "<el-table-column prop=\"prop\" label=\"列标题\"/>",
                Arrays.asList("type", "index", "label", "prop", "width", "min-width", "fixed", "sortable", "resizable", "formatter", "show-overflow-tooltip", "align", "header-align", "class-name", "label-class-name", "selectable", "reserve-selection", "filters", "filter-placement", "filter-multiple", "filter-method", "filtered-value"),
                Arrays.asList("header-click", "resize-proxy-click"));

        addComponent("el-tag", "标签", "<el-tag>标签内容</el-tag>",
                Arrays.asList("type", "closable", "hit", "color", "size", "effect", "disable-transitions", "round"),
                Arrays.asList("close", "click"));

        addComponent("el-progress", "进度条", "<el-progress :percentage=\"60\"/>",
                Arrays.asList("percentage", "type", "stroke-width", "color", "show-text", "text-inside", "status", "indeterminate", "duration"),
                Arrays.asList("change"));

        addComponent("el-tree", "树形控件", "<el-tree :data=\"data\" :props=\"defaultProps\"/>",
                Arrays.asList("data", "props", "node-key", "props", "highlight-current", "default-expand-all", "expand-on-click-node", "auto-expand-parent", "default-expanded-keys", "default-checked-keys", "show-checkbox", "check-strictly", "default-expand-all", "expand-all", "filter-node-method", "accordion", "indent", "lazy", "load"),
                Arrays.asList("node-click", "node-contextmenu", "check-change", "check", "current-change", "node-expand", "node-collapse", "node-drag-start", "node-drag-end", "node-drop"));

        addComponent("el-pagination", "分页", "<el-pagination :current-page=\"1\" :total=\"100\"/>",
                Arrays.asList("total", "page-size", "pager-count", "current-page", "layout", "page-sizes", "popper-class", "prev-text", "next-text", "disabled", "hide-on-single-page"),
                Arrays.asList("current-change", "size-change", "prev-click", "next-click"));

        addComponent("el-menu", "导航菜单", "<el-menu default-active=\"1\">\n  <el-menu-item index=\"1\">导航</el-menu-item>\n</el-menu>",
                Arrays.asList("mode", "default-active", "default-openeds", "unique-opened", "menu-trigger", "collapse", "background-color", "text-color", "active-text-color", "ellipsis", "ellipsis-icon"),
                Arrays.asList("open", "close", "select"));

        addComponent("el-menu-item", "菜单项", "<el-menu-item index=\"1\">导航</el-menu-item>",
                Arrays.asList("index", "disabled", "icon", "route"),
                Arrays.asList("click"));

        addComponent("el-breadcrumb", "面包屑", "<el-breadcrumb separator=\"/\">\n  <el-breadcrumb-item>首页</el-breadcrumb-item>\n</el-breadcrumb>",
                Arrays.asList("separator", "separator-class"));

        addComponent("el-breadcrumb-item", "面包屑项", "<el-breadcrumb-item>首页</el-breadcrumb-item>",
                Arrays.asList("to", "replace"));

        addComponent("el-tabs", "标签页", "<el-tabs v-model=\"activeName\">\n  <el-tab-pane label=\"用户\" name=\"first\"></el-tab-pane>\n</el-tabs>",
                Arrays.asList("v-model", "type", "tab-position", "stretch", "animated", "lazy"),
                Arrays.asList("tab-click", "tab-change", "edit", "remove-tab"));

        addComponent("el-tab-pane", "标签页面板", "<el-tab-pane label=\"标题\" name=\"name\">内容</el-tab-pane>",
                Arrays.asList("label", "name", "disabled", "closable", "lazy"),
                Arrays.asList("click"));

        addComponent("el-alert", "提示", "<el-alert title=\"成功提示\" type=\"success\"/>",
                Arrays.asList("title", "type", "description", "closable", "show-icon", "center", "close-text", "closeable", "effect"),
                Arrays.asList("close"));

        addComponent("el-dialog", "对话框", "<el-dialog title=\"标题\" v-model=\"dialogVisible\">\n  内容区域\n</el-dialog>",
                Arrays.asList("title", "v-model", "width", "top", "modal", "modal-append-to-body", "append-to-body", "lock-scroll", "close-on-click-modal", "close-on-press-escape", "show-close", "destroy-on-close", "center", "align-center", "fullscreen", "draggable", "overflow"),
                Arrays.asList("open", "close", "closed", "update:visible"));

        addComponent("el-drawer", "抽屉", "<el-drawer title=\"标题\" v-model=\"drawer\">\n  内容区域\n</el-drawer>",
                Arrays.asList("title", "v-model", "direction", "size", "with-header", "modal", "modal-append-to-body", "append-to-body", "lock-scroll", "close-on-click-modal", "close-on-press-escape", "show-close", "destroy-on-close", "wrapperClosable", "size", "z-index"),
                Arrays.asList("open", "close", "closed", "update:modelValue"));

        addComponent("el-form", "表单", "<el-form :model=\"form\" :rules=\"rules\">\n  <el-form-item label=\"名称\" prop=\"name\">\n    <el-input v-model=\"form.name\"/>\n  </el-form-item>\n</el-form>",
                Arrays.asList("model", "rules", "label-position", "label-width", "label-suffix", "hide-required-asterisk", "show-message", "inline-message", "status-icon", "validate-on-rule-change", "size", "disabled", "scroll-to-error", "scroll-into-view"),
                Arrays.asList("validate", "validate-field", "clear-validate", "reset-fields"));

        addComponent("el-form-item", "表单项", "<el-form-item label=\"名称\" prop=\"name\">\n  <el-input v-model=\"form.name\"/>\n</el-form-item>",
                Arrays.asList("label", "prop", "rules", "error", "required", "inline-message", "show-message", "size", "style", "class"),
                Arrays.asList("validate"));

        addComponent("el-switch", "开关", "<el-switch v-model=\"value\"/>",
                Arrays.asList("v-model", "disabled", "loading", "width", "inline-prompt", "active-icon", "inactive-icon", "active-color", "inactive-color", "active-text", "inactive-text", "active-value", "inactive-value", "name", "validate-event"),
                Arrays.asList("change", "update:modelValue"));

        addComponent("el-slider", "滑块", "<el-slider v-model=\"value\"/>",
                Arrays.asList("v-model", "min", "max", "step", "show-input", "show-input-controls", "input-size", "show-stops", "show-tooltip", "format-tooltip", "range", "vertical", "height", "label", "debounce", "tooltip-class", "marks"),
                Arrays.asList("change", "input", "update:modelValue"));

        addComponent("el-time-picker", "时间选择器", "<el-time-picker v-model=\"value\" placeholder=\"选择时间\"/>",
                Arrays.asList("v-model", "placeholder", "disabled", "editable", "clearable", "size", "format", "value-format", "default-value", "prefix-icon", "clear-icon", "is-range", "arrow-control", "align", "popper-class", "range-separator", "default-start-time", "default-end-time"),
                Arrays.asList("change", "blur", "focus", "update:modelValue"));

        addComponent("el-date-picker", "日期选择器", "<el-date-picker v-model=\"value\" type=\"date\" placeholder=\"选择日期\"/>",
                Arrays.asList("v-model", "type", "placeholder", "disabled", "clearable", "size", "format", "value-format", "date-format", "prepend", "append", "start-placeholder", "end-placeholder", "default-value", "default-time", "unlink-panels", "prefix-icon", "clear-icon", "shortcuts", "disabled-date", "cell-class-name", "calendars"),
                Arrays.asList("change", "blur", "focus", "update:modelValue", "panel-change"));

        addComponent("el-cascader", "级联选择器", "<el-cascader v-model=\"value\" :options=\"options\"/>",
                Arrays.asList("v-model", "options", "props", "size", "placeholder", "disabled", "clearable", "filterable", "filter-method", "debounce", "before-filter", "popper-class", "popper-append-to-body", "expand-trigger", "show-all-levels", "check-strictly", "emit-path", "filter", "manual", "menu-class", "max-collapse-ensure"),
                Arrays.asList("change", "expand-change", "blur", "focus", "visible-change"));

        addComponent("el-upload", "上传", "<el-upload action=\"/upload\" :auto-upload=\"false\">\n  <el-button>点击上传</el-button>\n</el-upload>",
                Arrays.asList("action", "headers", "method", "multiple", "data", "name", "with-credentials", "show-file-list", "drag", "accept", "auto-upload", "limit", "http-request", "disabled", "list-type", "file-list", "auto-upload", "upload-raw"),
                Arrays.asList("change", "success", "error", "progress", "exceed", "preview", "remove", "update:file-list"));

        addComponent("el-container", "布局容器", "<el-container>\n  <el-header></el-header>\n  <el-container>\n    <el-aside></el-aside>\n    <el-main></el-main>\n  </el-container>\n  <el-footer></el-footer>\n</el-container>",
                Arrays.asList("direction"));

        addComponent("el-header", "顶部", "<el-header>顶部内容</el-header>",
                Arrays.asList("height"));

        addComponent("el-aside", "侧边栏", "<el-aside width=\"200px\">侧边栏内容</el-aside>",
                Arrays.asList("width"));

        addComponent("el-main", "主要内容", "<el-main>主体内容</el-main>");

        addComponent("el-footer", "底部", "<el-footer>底部内容</el-footer>",
                Arrays.asList("height"));

        addComponent("el-row", "行", "<el-row :gutter=\"20\">\n  <el-col :span=\"12\"></el-col>\n</el-row>",
                Arrays.asList("gutter", "type", "justify", "align", "tag"),
                Arrays.asList("click"));

        addComponent("el-col", "列", "<el-col :span=\"12\"><div></div></el-col>",
                Arrays.asList("span", "offset", "push", "pull", "xs", "sm", "md", "lg", "xl", "tag"),
                Arrays.asList("click"));

        addComponent("el-icon", "图标", "<el-icon><图标名/></el-icon>");

        addComponent("el-avatar", "头像", "<el-avatar :size=\"60\">User</el-avatar>",
                Arrays.asList("size", "src", "src-set", "alt", "fit", "icon", "loading", "error"),
                Arrays.asList("error"));

        addComponent("el-dropdown", "下拉菜单", "<el-dropdown>\n  <span>菜单</span>\n  <template #dropdown>\n    <el-dropdown-menu>\n      <el-dropdown-item>操作1</el-dropdown-item>\n    </el-dropdown-menu>\n  </template>\n</el-dropdown>",
                Arrays.asList("type", "trigger", "size", "max-height", "hide-on-click", "trigger-on-click", "router", "replace", "split-button", "hide-timeout", "show-timeout", "tabindex"),
                Arrays.asList("click", "command", "visible-change"));

        addComponent("el-dropdown-menu", "下拉菜单项容器", "<el-dropdown-menu>\n  <el-dropdown-item>操作</el-dropdown-item>\n</el-dropdown-menu>");

        addComponent("el-dropdown-item", "菜单项", "<el-dropdown-item>操作</el-dropdown-item>",
                Arrays.asList("command", "disabled", "divided", "icon"),
                Arrays.asList("click"));

        addComponent("el-card", "卡片", "<el-card>\n  <div>卡片内容</div>\n</el-card>",
                Arrays.asList("body-style", "shadow", "header"),
                Arrays.asList("click"));

        addComponent("el-timeline", "时间线", "<el-timeline>\n  <el-timeline-item timestamp=\"2024-01-01\">内容</el-timeline-item>\n</el-timeline>");

        addComponent("el-timeline-item", "时间线项", "<el-timeline-item timestamp=\"时间\" placement=\"top\">内容</el-timeline-item>",
                Arrays.asList("timestamp", "placement", "type", "color", "hollow", "size", "icon", "fix-utc-offset"),
                Arrays.asList("click"));

        addComponent("el-empty", "空状态", "<el-empty description=\"暂无数据\"/>",
                Arrays.asList("image", "description", "image-size"),
                Arrays.asList("click"));

        addComponent("el-divider", "分割线", "<el-divider>文字</el-divider>",
                Arrays.asList("direction", "content-position", "border-style", "class-style"),
                Arrays.asList("click"));

        addComponent("el-skeleton", "骨架屏", "<el-skeleton :rows=\"3\"/>",
                Arrays.asList("animated", "rows", "rows-width", "rows-height", "throttle", "loading", "template"));

        addComponent("el-skeleton-item", "骨架屏项", "<el-skeleton-item variant=\"image\"/>",
                Arrays.asList("variant"));

        addComponent("el-result", "结果页", "<el-result icon=\"success\" title=\"title\" sub-title=\"sub-title\">\n  <template #extra>\n    <el-button type=\"primary\">返回</el-button>\n  </template>\n</el-result>",
                Arrays.asList("icon", "title", "sub-title"),
                Arrays.asList("click"));

        addComponent("el-statistic", "统计", "<el-statistic title=\"总销售额\" :value=\"1000\"/>",
                Arrays.asList("title", "value", "precision", "prefix", "suffix", "decimal-separator", "group-separator", "loading", "count-up", "count-up-duration", "count-up-start-val", "count-up-decimal", "count-up-decimals", "count-up-options"),
                Arrays.asList("click"));

        addComponent("el-descriptions", "描述列表", "<el-descriptions title=\"用户信息\" :column=\"2\" border>\n  <el-descriptions-item label=\"用户名\">kooriookami</el-descriptions-item>\n</el-descriptions>",
                Arrays.asList("column", "border", "direction", "size", "title", "extra", "column-spacing", "label-width", "label-class-name", "content-class-name", "colon", "loading"),
                Arrays.asList("click"));

        addComponent("el-descriptions-item", "描述项", "<el-descriptions-item label=\"用户名\">kooriookami</el-descriptions-item>",
                Arrays.asList("label", "span", "width", "min-width", "align", "label-align", "class-name", "content-class-name"));

        addComponent("el-calendar", "日历", "<el-calendar v-model=\"value\"/>",
                Arrays.asList("v-model", "range", "first-day-of-week", "disabled-date"),
                Arrays.asList("date-change"));

        addComponent("el-backtop", "回到顶部", "<el-backtop :right=\"100\" :bottom=\"100\"/>",
                Arrays.asList("target", "visibility-height", "right", "bottom", "on-click", "smooth"),
                Arrays.asList("click"));

        addComponent("el-infinite-scroll", "无限滚动", "<div v-infinite-scroll=\"load\">内容</div>",
                Arrays.asList("v-infinite-scroll", "disabled", "distance", "interval", "immediate"));
    }

    private static void addComponent(String tag, String name, String template, List<String> attrs, List<String> events) {
        COMPONENTS.put(tag, new ComponentInfo(tag, name, template, attrs, events));
    }

    private static void addComponent(String tag, String name, String template, List<String> attrs) {
        COMPONENTS.put(tag, new ComponentInfo(tag, name, template, attrs, new ArrayList<>()));
    }

    private static void addComponent(String tag, String name, List<ComponentAttribute> attrs, List<String> events) {
        COMPONENTS.put(tag, new ComponentInfo(tag, name, attrs, events));
    }

    private static void addComponent(String tag, String name, String template) {
        COMPONENTS.put(tag, new ComponentInfo(tag, name, template, new ArrayList<>(), new ArrayList<>()));
    }

    public static class ComponentInfo {
        public String tag;
        public String name;
        public String template;
        public List<String> attrs;
        public List<String> events;
        public List<ComponentAttribute> attributes;

        public ComponentInfo(String tag, String name, String template, List<String> attrs, List<String> events) {
            this.tag = tag;
            this.name = name;
            this.template = template;
            this.attrs = attrs;
            this.events = events;
        }

        public ComponentInfo(String tag, String name, List<ComponentAttribute> attrs, List<String> events) {
            this.tag = tag;
            this.name = name;
            this.attributes = attrs;
            this.events = events;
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
}
