// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataworks_public20240518.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link GetExtensionResponseBody} extends {@link TeaModel}
 *
 * <p>GetExtensionResponseBody</p>
 */
public class GetExtensionResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Extension")
    private Extension extension;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetExtensionResponseBody(Builder builder) {
        this.extension = builder.extension;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetExtensionResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return extension
     */
    public Extension getExtension() {
        return this.extension;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Extension extension; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetExtensionResponseBody model) {
            this.extension = model.extension;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The detailed information about the extension. This object may not be returned if the specified code does not exist.</p>
         */
        public Builder extension(Extension extension) {
            this.extension = extension;
            return this;
        }

        /**
         * <p>The unique identifier of the request. Provide this value when you troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>4BFA702A-9F6B-4ACF-81B5-0E6EF10EE822</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetExtensionResponseBody build() {
            return new GetExtensionResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetExtensionResponseBody} extends {@link TeaModel}
     *
     * <p>GetExtensionResponseBody</p>
     */
    public static class BindEventList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EventCode")
        private String eventCode;

        @com.aliyun.core.annotation.NameInMap("EventName")
        private String eventName;

        private BindEventList(Builder builder) {
            this.eventCode = builder.eventCode;
            this.eventName = builder.eventName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static BindEventList create() {
            return builder().build();
        }

        /**
         * @return eventCode
         */
        public String getEventCode() {
            return this.eventCode;
        }

        /**
         * @return eventName
         */
        public String getEventName() {
            return this.eventName;
        }

        public static final class Builder {
            private String eventCode; 
            private String eventName; 

            private Builder() {
            } 

            private Builder(BindEventList model) {
                this.eventCode = model.eventCode;
                this.eventName = model.eventName;
            } 

            /**
             * <p>The code of the extension point event. You can use this value as the EventCode parameter for ListEnabledExtensionsForProject.</p>
             * 
             * <strong>example:</strong>
             * <p>commit-file</p>
             */
            public Builder eventCode(String eventCode) {
                this.eventCode = eventCode;
                return this;
            }

            /**
             * <p>The name of the extension point event.</p>
             * 
             * <strong>example:</strong>
             * <p>Pre-submission event for a file</p>
             */
            public Builder eventName(String eventName) {
                this.eventName = eventName;
                return this;
            }

            public BindEventList build() {
                return new BindEventList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetExtensionResponseBody} extends {@link TeaModel}
     *
     * <p>GetExtensionResponseBody</p>
     */
    public static class EventCategoryList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CategoryCode")
        private String categoryCode;

        @com.aliyun.core.annotation.NameInMap("CategoryName")
        private String categoryName;

        private EventCategoryList(Builder builder) {
            this.categoryCode = builder.categoryCode;
            this.categoryName = builder.categoryName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static EventCategoryList create() {
            return builder().build();
        }

        /**
         * @return categoryCode
         */
        public String getCategoryCode() {
            return this.categoryCode;
        }

        /**
         * @return categoryName
         */
        public String getCategoryName() {
            return this.categoryName;
        }

        public static final class Builder {
            private String categoryCode; 
            private String categoryName; 

            private Builder() {
            } 

            private Builder(EventCategoryList model) {
                this.categoryCode = model.categoryCode;
                this.categoryName = model.categoryName;
            } 

            /**
             * <p>The code of the event category. A single category can contain multiple extension point events.</p>
             * 
             * <strong>example:</strong>
             * <p>file-change</p>
             */
            public Builder categoryCode(String categoryCode) {
                this.categoryCode = categoryCode;
                return this;
            }

            /**
             * <p>The name of the event category.</p>
             * 
             * <strong>example:</strong>
             * <p>File change</p>
             */
            public Builder categoryName(String categoryName) {
                this.categoryName = categoryName;
                return this;
            }

            public EventCategoryList build() {
                return new EventCategoryList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetExtensionResponseBody} extends {@link TeaModel}
     *
     * <p>GetExtensionResponseBody</p>
     */
    public static class Extension extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BindEventList")
        private java.util.List<BindEventList> bindEventList;

        @com.aliyun.core.annotation.NameInMap("DetailUrl")
        private String detailUrl;

        @com.aliyun.core.annotation.NameInMap("EventCategoryList")
        private java.util.List<EventCategoryList> eventCategoryList;

        @com.aliyun.core.annotation.NameInMap("ExtensionCode")
        private String extensionCode;

        @com.aliyun.core.annotation.NameInMap("ExtensionDesc")
        private String extensionDesc;

        @com.aliyun.core.annotation.NameInMap("ExtensionName")
        private String extensionName;

        @com.aliyun.core.annotation.NameInMap("HelpDocUrl")
        private String helpDocUrl;

        @com.aliyun.core.annotation.NameInMap("OptionSetting")
        private String optionSetting;

        @com.aliyun.core.annotation.NameInMap("ParameterSetting")
        private String parameterSetting;

        @com.aliyun.core.annotation.NameInMap("ProjectTesting")
        private Long projectTesting;

        @com.aliyun.core.annotation.NameInMap("Status")
        private Integer status;

        private Extension(Builder builder) {
            this.bindEventList = builder.bindEventList;
            this.detailUrl = builder.detailUrl;
            this.eventCategoryList = builder.eventCategoryList;
            this.extensionCode = builder.extensionCode;
            this.extensionDesc = builder.extensionDesc;
            this.extensionName = builder.extensionName;
            this.helpDocUrl = builder.helpDocUrl;
            this.optionSetting = builder.optionSetting;
            this.parameterSetting = builder.parameterSetting;
            this.projectTesting = builder.projectTesting;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Extension create() {
            return builder().build();
        }

        /**
         * @return bindEventList
         */
        public java.util.List<BindEventList> getBindEventList() {
            return this.bindEventList;
        }

        /**
         * @return detailUrl
         */
        public String getDetailUrl() {
            return this.detailUrl;
        }

        /**
         * @return eventCategoryList
         */
        public java.util.List<EventCategoryList> getEventCategoryList() {
            return this.eventCategoryList;
        }

        /**
         * @return extensionCode
         */
        public String getExtensionCode() {
            return this.extensionCode;
        }

        /**
         * @return extensionDesc
         */
        public String getExtensionDesc() {
            return this.extensionDesc;
        }

        /**
         * @return extensionName
         */
        public String getExtensionName() {
            return this.extensionName;
        }

        /**
         * @return helpDocUrl
         */
        public String getHelpDocUrl() {
            return this.helpDocUrl;
        }

        /**
         * @return optionSetting
         */
        public String getOptionSetting() {
            return this.optionSetting;
        }

        /**
         * @return parameterSetting
         */
        public String getParameterSetting() {
            return this.parameterSetting;
        }

        /**
         * @return projectTesting
         */
        public Long getProjectTesting() {
            return this.projectTesting;
        }

        /**
         * @return status
         */
        public Integer getStatus() {
            return this.status;
        }

        public static final class Builder {
            private java.util.List<BindEventList> bindEventList; 
            private String detailUrl; 
            private java.util.List<EventCategoryList> eventCategoryList; 
            private String extensionCode; 
            private String extensionDesc; 
            private String extensionName; 
            private String helpDocUrl; 
            private String optionSetting; 
            private String parameterSetting; 
            private Long projectTesting; 
            private Integer status; 

            private Builder() {
            } 

            private Builder(Extension model) {
                this.bindEventList = model.bindEventList;
                this.detailUrl = model.detailUrl;
                this.eventCategoryList = model.eventCategoryList;
                this.extensionCode = model.extensionCode;
                this.extensionDesc = model.extensionDesc;
                this.extensionName = model.extensionName;
                this.helpDocUrl = model.helpDocUrl;
                this.optionSetting = model.optionSetting;
                this.parameterSetting = model.parameterSetting;
                this.projectTesting = model.projectTesting;
                this.status = model.status;
            } 

            /**
             * <p>The list of extension point events bound to the extension.</p>
             */
            public Builder bindEventList(java.util.List<BindEventList> bindEventList) {
                this.bindEventList = bindEventList;
                return this;
            }

            /**
             * <p>The URL of the details page configured by the extension developer to view check details.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/sql-check/details">https://example.com/sql-check/details</a></p>
             */
            public Builder detailUrl(String detailUrl) {
                this.detailUrl = detailUrl;
                return this;
            }

            /**
             * <p>The list of categories to which the events bound to the extension belong.</p>
             */
            public Builder eventCategoryList(java.util.List<EventCategoryList> eventCategoryList) {
                this.eventCategoryList = eventCategoryList;
                return this;
            }

            /**
             * <p>The unique code of the extension. You can use this code to query details, or enable or disable the extension in a workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>a12bc3456789426e9f013ab456789def</p>
             */
            public Builder extensionCode(String extensionCode) {
                this.extensionCode = extensionCode;
                return this;
            }

            /**
             * <p>The feature description of the extension.</p>
             * 
             * <strong>example:</strong>
             * <p>Checks whether the code complies with team specifications before an SQL file is submitted</p>
             */
            public Builder extensionDesc(String extensionDesc) {
                this.extensionDesc = extensionDesc;
                return this;
            }

            /**
             * <p>The name of the extension.</p>
             * 
             * <strong>example:</strong>
             * <p>SQL submission specification check</p>
             */
            public Builder extensionName(String extensionName) {
                this.extensionName = extensionName;
                return this;
            }

            /**
             * <p>The URL of the help documentation for the extension.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/sql-check/guide">https://example.com/sql-check/guide</a></p>
             */
            public Builder helpDocUrl(String helpDocUrl) {
                this.helpDocUrl = helpDocUrl;
                return this;
            }

            /**
             * <p>The extension options defined by the developer, represented as a JSON string. For more information, see <a href="https://www.alibabacloud.com/help/en/dataworks/user-guide/define-options-for-an-extension">Define options for an extension</a>.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;type&quot;:&quot;object&quot;,&quot;properties&quot;:{&quot;maxLength&quot;:{&quot;type&quot;:&quot;string&quot;,&quot;title&quot;:&quot;Maximum SQL length&quot;,&quot;x-decorator&quot;:&quot;FormItem&quot;,&quot;x-component&quot;:&quot;Input&quot;}}}</p>
             */
            public Builder optionSetting(String optionSetting) {
                this.optionSetting = optionSetting;
                return this;
            }

            /**
             * <p>The parameter settings of the extension, which can be used to limit the scope of application. For more information, see <a href="https://www.alibabacloud.com/help/en/dataworks/user-guide/configure-extension-parameters">Configure extension parameters</a>.</p>
             * 
             * <strong>example:</strong>
             * <p>extension.project.disabled=123458</p>
             */
            public Builder parameterSetting(String parameterSetting) {
                this.parameterSetting = parameterSetting;
                return this;
            }

            /**
             * <p>The ID of the test workspace specified during extension registration. To check whether the extension applies in a workspace, use the ID of the target workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>123457</p>
             */
            public Builder projectTesting(Long projectTesting) {
                this.projectTesting = projectTesting;
                return this;
            }

            /**
             * <p>The status of the extension. Valid values:</p>
             * <ul>
             * <li>0: testing.</li>
             * <li>1: online.</li>
             * <li>2: disabled.</li>
             * <li>3: invalid.</li>
             * <li>4: pending approval.</li>
             * <li>5: approved.</li>
             * <li>6: rejected.
             * To check whether the extension is enabled in a workspace, call the ListEnabledExtensionsForProject operation.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder status(Integer status) {
                this.status = status;
                return this;
            }

            public Extension build() {
                return new Extension(this);
            } 

        } 

    }
}
