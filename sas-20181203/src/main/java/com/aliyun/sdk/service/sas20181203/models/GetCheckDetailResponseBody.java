// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link GetCheckDetailResponseBody} extends {@link TeaModel}
 *
 * <p>GetCheckDetailResponseBody</p>
 */
public class GetCheckDetailResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AssistInfo")
    private AssistInfo assistInfo;

    @com.aliyun.core.annotation.NameInMap("CustomConfigs")
    private java.util.List<CustomConfigs> customConfigs;

    @com.aliyun.core.annotation.NameInMap("Description")
    private Description description;

    @com.aliyun.core.annotation.NameInMap("RepairReset")
    @Deprecated
    private String repairReset;

    @com.aliyun.core.annotation.NameInMap("RepairSetting")
    private RepairSetting repairSetting;

    @com.aliyun.core.annotation.NameInMap("RepairSupportType")
    @Deprecated
    private Integer repairSupportType;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Solution")
    private Solution solution;

    private GetCheckDetailResponseBody(Builder builder) {
        this.assistInfo = builder.assistInfo;
        this.customConfigs = builder.customConfigs;
        this.description = builder.description;
        this.repairReset = builder.repairReset;
        this.repairSetting = builder.repairSetting;
        this.repairSupportType = builder.repairSupportType;
        this.requestId = builder.requestId;
        this.solution = builder.solution;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetCheckDetailResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return assistInfo
     */
    public AssistInfo getAssistInfo() {
        return this.assistInfo;
    }

    /**
     * @return customConfigs
     */
    public java.util.List<CustomConfigs> getCustomConfigs() {
        return this.customConfigs;
    }

    /**
     * @return description
     */
    public Description getDescription() {
        return this.description;
    }

    /**
     * @return repairReset
     */
    public String getRepairReset() {
        return this.repairReset;
    }

    /**
     * @return repairSetting
     */
    public RepairSetting getRepairSetting() {
        return this.repairSetting;
    }

    /**
     * @return repairSupportType
     */
    public Integer getRepairSupportType() {
        return this.repairSupportType;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return solution
     */
    public Solution getSolution() {
        return this.solution;
    }

    public static final class Builder {
        private AssistInfo assistInfo; 
        private java.util.List<CustomConfigs> customConfigs; 
        private Description description; 
        private String repairReset; 
        private RepairSetting repairSetting; 
        private Integer repairSupportType; 
        private String requestId; 
        private Solution solution; 

        private Builder() {
        } 

        private Builder(GetCheckDetailResponseBody model) {
            this.assistInfo = model.assistInfo;
            this.customConfigs = model.customConfigs;
            this.description = model.description;
            this.repairReset = model.repairReset;
            this.repairSetting = model.repairSetting;
            this.repairSupportType = model.repairSupportType;
            this.requestId = model.requestId;
            this.solution = model.solution;
        } 

        /**
         * <p>The help information for the check item.</p>
         */
        public Builder assistInfo(AssistInfo assistInfo) {
            this.assistInfo = assistInfo;
            return this;
        }

        /**
         * <p>The list of custom configuration items for the check item.</p>
         */
        public Builder customConfigs(java.util.List<CustomConfigs> customConfigs) {
            this.customConfigs = customConfigs;
            return this;
        }

        /**
         * <p>The description of the check item.</p>
         */
        public Builder description(Description description) {
            this.description = description;
            return this;
        }

        /**
         * <blockquote>
         * <p>Notice: This parameter is deprecated.</notice></p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder repairReset(String repairReset) {
            this.repairReset = repairReset;
            return this;
        }

        /**
         * <p>The detailed repair settings for the check item.</p>
         */
        public Builder repairSetting(RepairSetting repairSetting) {
            this.repairSetting = repairSetting;
            return this;
        }

        /**
         * <blockquote>
         * <p>Notice: This parameter is deprecated.</notice></p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder repairSupportType(Integer repairSupportType) {
            this.repairSupportType = repairSupportType;
            return this;
        }

        /**
         * <p>The ID of the request. The ID is a unique identifier generated by Alibaba Cloud for the request and can be used to troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>15A6ED6A-DBFE-5255-A248-289907809BEC</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The Solutions for the check item risk.</p>
         */
        public Builder solution(Solution solution) {
            this.solution = solution;
            return this;
        }

        public GetCheckDetailResponseBody build() {
            return new GetCheckDetailResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetCheckDetailResponseBody} extends {@link TeaModel}
     *
     * <p>GetCheckDetailResponseBody</p>
     */
    public static class AssistInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Link")
        private String link;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private AssistInfo(Builder builder) {
            this.link = builder.link;
            this.type = builder.type;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AssistInfo create() {
            return builder().build();
        }

        /**
         * @return link
         */
        public String getLink() {
            return this.link;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String link; 
            private String type; 
            private String value; 

            private Builder() {
            } 

            private Builder(AssistInfo model) {
                this.link = model.link;
                this.type = model.type;
                this.value = model.value;
            } 

            /**
             * <p>The link to the help information when the help information type is link.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://www.alibabacloud.com/help/en/resource-access-management/latest/faq-about-ram-users">https://www.alibabacloud.com/help/en/resource-access-management/latest/faq-about-ram-users</a></p>
             */
            public Builder link(String link) {
                this.link = link;
                return this;
            }

            /**
             * <p>The type of the help information for the check item risk. Valid values:</p>
             * <ul>
             * <li><strong>text</strong>: text</li>
             * <li><strong>link</strong>: link</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>text</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The text content of the help information when the help information type is text.</p>
             * 
             * <strong>example:</strong>
             * <p>Configure an IP address whitelist</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public AssistInfo build() {
                return new AssistInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetCheckDetailResponseBody} extends {@link TeaModel}
     *
     * <p>GetCheckDetailResponseBody</p>
     */
    public static class CustomConfigs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DefaultValue")
        private String defaultValue;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("ShowName")
        private String showName;

        @com.aliyun.core.annotation.NameInMap("TypeDefine")
        private String typeDefine;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private CustomConfigs(Builder builder) {
            this.defaultValue = builder.defaultValue;
            this.name = builder.name;
            this.showName = builder.showName;
            this.typeDefine = builder.typeDefine;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CustomConfigs create() {
            return builder().build();
        }

        /**
         * @return defaultValue
         */
        public String getDefaultValue() {
            return this.defaultValue;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return showName
         */
        public String getShowName() {
            return this.showName;
        }

        /**
         * @return typeDefine
         */
        public String getTypeDefine() {
            return this.typeDefine;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String defaultValue; 
            private String name; 
            private String showName; 
            private String typeDefine; 
            private String value; 

            private Builder() {
            } 

            private Builder(CustomConfigs model) {
                this.defaultValue = model.defaultValue;
                this.name = model.name;
                this.showName = model.showName;
                this.typeDefine = model.typeDefine;
                this.value = model.value;
            } 

            /**
             * <p>The default string value of the custom configuration item.</p>
             * 
             * <strong>example:</strong>
             * <p>12</p>
             */
            public Builder defaultValue(String defaultValue) {
                this.defaultValue = defaultValue;
                return this;
            }

            /**
             * <p>The name of the custom configuration item. The name is unique within the same check item.</p>
             * 
             * <strong>example:</strong>
             * <p>SessionTimeMax</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The internationalized display name of the custom configuration item.</p>
             * 
             * <strong>example:</strong>
             * <p>Maximum session time</p>
             */
            public Builder showName(String showName) {
                this.showName = showName;
                return this;
            }

            /**
             * <p>The JSON string that defines the type of the custom configuration item.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;type&quot;:&quot;NUMBER&quot;,&quot;range&quot;:[1,24]}</p>
             */
            public Builder typeDefine(String typeDefine) {
                this.typeDefine = typeDefine;
                return this;
            }

            /**
             * <p>The user-configured string value of the custom configuration item.</p>
             * 
             * <strong>example:</strong>
             * <p>11</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public CustomConfigs build() {
                return new CustomConfigs(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetCheckDetailResponseBody} extends {@link TeaModel}
     *
     * <p>GetCheckDetailResponseBody</p>
     */
    public static class Description extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Link")
        private String link;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private Description(Builder builder) {
            this.link = builder.link;
            this.type = builder.type;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Description create() {
            return builder().build();
        }

        /**
         * @return link
         */
        public String getLink() {
            return this.link;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String link; 
            private String type; 
            private String value; 

            private Builder() {
            } 

            private Builder(Description model) {
                this.link = model.link;
                this.type = model.type;
                this.value = model.value;
            } 

            /**
             * <p>The link to the check item description.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://www.alibabacloud.com/help/en/object-storage-service/latest/tutorial-implement-data-sharing-across-departments-based-on-bucket-policies">https://www.alibabacloud.com/help/en/object-storage-service/latest/tutorial-implement-data-sharing-across-departments-based-on-bucket-policies</a></p>
             */
            public Builder link(String link) {
                this.link = link;
                return this;
            }

            /**
             * <p>The type of the description. The value is fixed to text.</p>
             * 
             * <strong>example:</strong>
             * <p>text</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The detailed information of the check item description.</p>
             * 
             * <strong>example:</strong>
             * <p>The MSE instance does not enable authentication by default. If public network access is enabled at the same time, the data in the configuration center may be dragged and there is a security risk.</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public Description build() {
                return new Description(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetCheckDetailResponseBody} extends {@link TeaModel}
     *
     * <p>GetCheckDetailResponseBody</p>
     */
    public static class FlowStep extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ShowText")
        private String showText;

        @com.aliyun.core.annotation.NameInMap("Step")
        private String step;

        private FlowStep(Builder builder) {
            this.showText = builder.showText;
            this.step = builder.step;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FlowStep create() {
            return builder().build();
        }

        /**
         * @return showText
         */
        public String getShowText() {
            return this.showText;
        }

        /**
         * @return step
         */
        public String getStep() {
            return this.step;
        }

        public static final class Builder {
            private String showText; 
            private String step; 

            private Builder() {
            } 

            private Builder(FlowStep model) {
                this.showText = model.showText;
                this.step = model.step;
            } 

            /**
             * <p>The descriptive text of the repair flow step.</p>
             * 
             * <strong>example:</strong>
             * <p>The first step is to open the calling interface.</p>
             */
            public Builder showText(String showText) {
                this.showText = showText;
                return this;
            }

            /**
             * <p>The sequence number of the repair flow step.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder step(String step) {
                this.step = step;
                return this;
            }

            public FlowStep build() {
                return new FlowStep(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetCheckDetailResponseBody} extends {@link TeaModel}
     *
     * <p>GetCheckDetailResponseBody</p>
     */
    public static class RepairConfigs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ConsoleParamType")
        private String consoleParamType;

        @com.aliyun.core.annotation.NameInMap("CustomFlag")
        private Boolean customFlag;

        @com.aliyun.core.annotation.NameInMap("DataTransformType")
        private String dataTransformType;

        @com.aliyun.core.annotation.NameInMap("DefaultValue")
        private String defaultValue;

        @com.aliyun.core.annotation.NameInMap("EmptyParamSwitch")
        private String emptyParamSwitch;

        @com.aliyun.core.annotation.NameInMap("ExclusiveName")
        private java.util.List<String> exclusiveName;

        @com.aliyun.core.annotation.NameInMap("FlowId")
        private String flowId;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("ShowName")
        private String showName;

        @com.aliyun.core.annotation.NameInMap("TypeDefine")
        private String typeDefine;

        @com.aliyun.core.annotation.NameInMap("UsageType")
        private String usageType;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private RepairConfigs(Builder builder) {
            this.consoleParamType = builder.consoleParamType;
            this.customFlag = builder.customFlag;
            this.dataTransformType = builder.dataTransformType;
            this.defaultValue = builder.defaultValue;
            this.emptyParamSwitch = builder.emptyParamSwitch;
            this.exclusiveName = builder.exclusiveName;
            this.flowId = builder.flowId;
            this.name = builder.name;
            this.showName = builder.showName;
            this.typeDefine = builder.typeDefine;
            this.usageType = builder.usageType;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RepairConfigs create() {
            return builder().build();
        }

        /**
         * @return consoleParamType
         */
        public String getConsoleParamType() {
            return this.consoleParamType;
        }

        /**
         * @return customFlag
         */
        public Boolean getCustomFlag() {
            return this.customFlag;
        }

        /**
         * @return dataTransformType
         */
        public String getDataTransformType() {
            return this.dataTransformType;
        }

        /**
         * @return defaultValue
         */
        public String getDefaultValue() {
            return this.defaultValue;
        }

        /**
         * @return emptyParamSwitch
         */
        public String getEmptyParamSwitch() {
            return this.emptyParamSwitch;
        }

        /**
         * @return exclusiveName
         */
        public java.util.List<String> getExclusiveName() {
            return this.exclusiveName;
        }

        /**
         * @return flowId
         */
        public String getFlowId() {
            return this.flowId;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return showName
         */
        public String getShowName() {
            return this.showName;
        }

        /**
         * @return typeDefine
         */
        public String getTypeDefine() {
            return this.typeDefine;
        }

        /**
         * @return usageType
         */
        public String getUsageType() {
            return this.usageType;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String consoleParamType; 
            private Boolean customFlag; 
            private String dataTransformType; 
            private String defaultValue; 
            private String emptyParamSwitch; 
            private java.util.List<String> exclusiveName; 
            private String flowId; 
            private String name; 
            private String showName; 
            private String typeDefine; 
            private String usageType; 
            private String value; 

            private Builder() {
            } 

            private Builder(RepairConfigs model) {
                this.consoleParamType = model.consoleParamType;
                this.customFlag = model.customFlag;
                this.dataTransformType = model.dataTransformType;
                this.defaultValue = model.defaultValue;
                this.emptyParamSwitch = model.emptyParamSwitch;
                this.exclusiveName = model.exclusiveName;
                this.flowId = model.flowId;
                this.name = model.name;
                this.showName = model.showName;
                this.typeDefine = model.typeDefine;
                this.usageType = model.usageType;
                this.value = model.value;
            } 

            /**
             * <p>Specifies whether the parameter type is displayed in the console. Valid values:</p>
             * <ul>
             * <li>0: Displays the parameter values for rollback and real-time assets.</li>
             * <li>1: Displays only the real-time values of the corresponding parameters for the asset.</li>
             * <li>2: Not displayed in the console.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder consoleParamType(String consoleParamType) {
                this.consoleParamType = consoleParamType;
                return this;
            }

            /**
             * <p>Specifies whether the repair parameter supports custom user configuration. Valid values:</p>
             * <ul>
             * <li><strong>true</strong>: Supported.</li>
             * <li><strong>false</strong>: Not supported.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder customFlag(Boolean customFlag) {
                this.customFlag = customFlag;
                return this;
            }

            /**
             * <p>Specifies whether the data is encrypted. Valid values:</p>
             * <ul>
             * <li>0: No encryption is required.</li>
             * <li>1: Encrypted transmission is required. </li>
             * <li>2: Encrypted transmission and secondary user confirmation are required.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder dataTransformType(String dataTransformType) {
                this.dataTransformType = dataTransformType;
                return this;
            }

            /**
             * <p>The default string value of the repair configuration parameter.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder defaultValue(String defaultValue) {
                this.defaultValue = defaultValue;
                return this;
            }

            /**
             * <p>Specifies whether the user needs to fill in this parameter. Valid values:</p>
             * <ul>
             * <li>0: The parameter has a default value.</li>
             * <li>1: The parameter does not have a default value, and the user must fill it in.</li>
             * <li>2: The parameter can be empty.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder emptyParamSwitch(String emptyParamSwitch) {
                this.emptyParamSwitch = emptyParamSwitch;
                return this;
            }

            /**
             * <p>The array of other repair configuration parameters that are incompatible with this parameter.</p>
             */
            public Builder exclusiveName(java.util.List<String> exclusiveName) {
                this.exclusiveName = exclusiveName;
                return this;
            }

            /**
             * <p>The ID of the repair configuration flow.</p>
             * 
             * <strong>example:</strong>
             * <p>64312d3ee19d470a9b54393dab****</p>
             */
            public Builder flowId(String flowId) {
                this.flowId = flowId;
                return this;
            }

            /**
             * <p>The name of the custom repair parameter. The name is unique within the same check item.</p>
             * 
             * <strong>example:</strong>
             * <p>navicat</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The display name of the user repair parameter settings.</p>
             * 
             * <strong>example:</strong>
             * <p>port</p>
             */
            public Builder showName(String showName) {
                this.showName = showName;
                return this;
            }

            /**
             * <p>The JSON string that defines the type of the custom configuration item.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;type&quot;:&quot;NUMBER&quot;,&quot;range&quot;:[1,24]}</p>
             */
            public Builder typeDefine(String typeDefine) {
                this.typeDefine = typeDefine;
                return this;
            }

            /**
             * <p>The usage type of the parameter. Valid values:</p>
             * <ul>
             * <li>1: Asset parameter required for repair.</li>
             * <li>2: Parameter transmitted by the user during repair.</li>
             * <li>3: Temporary parameter passed by the user.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder usageType(String usageType) {
                this.usageType = usageType;
                return this;
            }

            /**
             * <p>The user-configured string value of the repair parameter.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public RepairConfigs build() {
                return new RepairConfigs(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetCheckDetailResponseBody} extends {@link TeaModel}
     *
     * <p>GetCheckDetailResponseBody</p>
     */
    public static class RepairSetting extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FlowStep")
        private java.util.List<FlowStep> flowStep;

        @com.aliyun.core.annotation.NameInMap("RepairConfigs")
        private java.util.List<RepairConfigs> repairConfigs;

        @com.aliyun.core.annotation.NameInMap("RepairReset")
        private Boolean repairReset;

        @com.aliyun.core.annotation.NameInMap("RepairSupport")
        private Boolean repairSupport;

        @com.aliyun.core.annotation.NameInMap("RepairSupportType")
        private Integer repairSupportType;

        private RepairSetting(Builder builder) {
            this.flowStep = builder.flowStep;
            this.repairConfigs = builder.repairConfigs;
            this.repairReset = builder.repairReset;
            this.repairSupport = builder.repairSupport;
            this.repairSupportType = builder.repairSupportType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RepairSetting create() {
            return builder().build();
        }

        /**
         * @return flowStep
         */
        public java.util.List<FlowStep> getFlowStep() {
            return this.flowStep;
        }

        /**
         * @return repairConfigs
         */
        public java.util.List<RepairConfigs> getRepairConfigs() {
            return this.repairConfigs;
        }

        /**
         * @return repairReset
         */
        public Boolean getRepairReset() {
            return this.repairReset;
        }

        /**
         * @return repairSupport
         */
        public Boolean getRepairSupport() {
            return this.repairSupport;
        }

        /**
         * @return repairSupportType
         */
        public Integer getRepairSupportType() {
            return this.repairSupportType;
        }

        public static final class Builder {
            private java.util.List<FlowStep> flowStep; 
            private java.util.List<RepairConfigs> repairConfigs; 
            private Boolean repairReset; 
            private Boolean repairSupport; 
            private Integer repairSupportType; 

            private Builder() {
            } 

            private Builder(RepairSetting model) {
                this.flowStep = model.flowStep;
                this.repairConfigs = model.repairConfigs;
                this.repairReset = model.repairReset;
                this.repairSupport = model.repairSupport;
                this.repairSupportType = model.repairSupportType;
            } 

            /**
             * <p>The description of the repair flow.</p>
             */
            public Builder flowStep(java.util.List<FlowStep> flowStep) {
                this.flowStep = flowStep;
                return this;
            }

            /**
             * <p>The input parameter configuration information supported for the check item repair.</p>
             */
            public Builder repairConfigs(java.util.List<RepairConfigs> repairConfigs) {
                this.repairConfigs = repairConfigs;
                return this;
            }

            /**
             * <p>Specifies whether a restart is required after the repair operation for the check item. Valid values:</p>
             * <ul>
             * <li><strong>true</strong>: A restart is required.</li>
             * <li><strong>false</strong>: No restart is required.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder repairReset(Boolean repairReset) {
                this.repairReset = repairReset;
                return this;
            }

            /**
             * <p>Specifies whether the check item supports the repair feature. Valid values:</p>
             * <ul>
             * <li><strong>true</strong>: Supported.</li>
             * <li><strong>false</strong>: Not supported.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder repairSupport(Boolean repairSupport) {
                this.repairSupport = repairSupport;
                return this;
            }

            /**
             * <p>The type of repair supported by the check item. Valid values:</p>
             * <ul>
             * <li><strong>1</strong>: Supports repair and rollback operations.</li>
             * <li><strong>2</strong>: Supports repair but does not support rollback.</li>
             * <li><strong>3</strong>: Redirects to a third-party platform for operations.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder repairSupportType(Integer repairSupportType) {
                this.repairSupportType = repairSupportType;
                return this;
            }

            public RepairSetting build() {
                return new RepairSetting(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetCheckDetailResponseBody} extends {@link TeaModel}
     *
     * <p>GetCheckDetailResponseBody</p>
     */
    public static class Solution extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Link")
        private String link;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private Solution(Builder builder) {
            this.link = builder.link;
            this.type = builder.type;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Solution create() {
            return builder().build();
        }

        /**
         * @return link
         */
        public String getLink() {
            return this.link;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String link; 
            private String type; 
            private String value; 

            private Builder() {
            } 

            private Builder(Solution model) {
                this.link = model.link;
                this.type = model.type;
                this.value = model.value;
            } 

            /**
             * <p>The link to the Solutions when the Solutions type is link.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://www.alibabacloud.com/help/en/object-storage-service/latest/tutorial-implement-data-sharing-across-departments-based-on-bucket-policies">https://www.alibabacloud.com/help/en/object-storage-service/latest/tutorial-implement-data-sharing-across-departments-based-on-bucket-policies</a></p>
             */
            public Builder link(String link) {
                this.link = link;
                return this;
            }

            /**
             * <p>The type of the Solutions for the check item risk. Valid values:</p>
             * <ul>
             * <li><strong>text</strong>: text</li>
             * <li><strong>link</strong>: link</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>text</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The text content of the Solutions when the Solutions type is text.</p>
             * 
             * <strong>example:</strong>
             * <p>Enter the MSE product console - registration and configuration center - instance list, click the corresponding instance name to enter the instance details, find the public network whitelist setting option in the basic information, and configure the whitelist according to business needs. It is forbidden to configure 0.0.0.0 or the whitelist as null.</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public Solution build() {
                return new Solution(this);
            } 

        } 

    }
}
