// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataphin_public20230630.models;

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
 * {@link ParseLogicalTableDependencyResponseBody} extends {@link TeaModel}
 *
 * <p>ParseLogicalTableDependencyResponseBody</p>
 */
public class ParseLogicalTableDependencyResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("HttpStatusCode")
    private Integer httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private ParseLogicalTableDependencyResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.httpStatusCode = builder.httpStatusCode;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ParseLogicalTableDependencyResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return httpStatusCode
     */
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String code; 
        private Data data; 
        private Integer httpStatusCode; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(ParseLogicalTableDependencyResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The result code of the request. If the request fails, use this code together with Message to troubleshoot parameter, permission, or business validation errors.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The parsing result and optional root node of the current working version. This data is not written to the scheduling configuration.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The HTTP status code of the current request. The business success depends on Success and the specific operation result.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The description of the request result. If the request fails, use this message together with Code and RequestId to locate the issue.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The trace ID of the current request. Provide this value when troubleshooting API errors. Do not use it as a model ID or an asynchronous query credential.</p>
         * 
         * <strong>example:</strong>
         * <p>75DD06F8-1661-5A6E-B0A6-7E23133BDC60</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the current request is successful. If the value is false, check Code and Message. If the value is true, read Data.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public ParseLogicalTableDependencyResponseBody build() {
            return new ParseLogicalTableDependencyResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ParseLogicalTableDependencyResponseBody} extends {@link TeaModel}
     *
     * <p>ParseLogicalTableDependencyResponseBody</p>
     */
    public static class DependencyPeriod extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DependencyPeriodType")
        private String dependencyPeriodType;

        @com.aliyun.core.annotation.NameInMap("PeriodOffset")
        private Integer periodOffset;

        private DependencyPeriod(Builder builder) {
            this.dependencyPeriodType = builder.dependencyPeriodType;
            this.periodOffset = builder.periodOffset;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DependencyPeriod create() {
            return builder().build();
        }

        /**
         * @return dependencyPeriodType
         */
        public String getDependencyPeriodType() {
            return this.dependencyPeriodType;
        }

        /**
         * @return periodOffset
         */
        public Integer getPeriodOffset() {
            return this.periodOffset;
        }

        public static final class Builder {
            private String dependencyPeriodType; 
            private Integer periodOffset; 

            private Builder() {
            } 

            private Builder(DependencyPeriod model) {
                this.dependencyPeriodType = model.dependencyPeriodType;
                this.periodOffset = model.periodOffset;
            } 

            /**
             * <p>The dependency period type of the root node. The value is fixed to CURRENT_PERIOD.</p>
             * 
             * <strong>example:</strong>
             * <p>CURRENT_PERIOD</p>
             */
            public Builder dependencyPeriodType(String dependencyPeriodType) {
                this.dependencyPeriodType = dependencyPeriodType;
                return this;
            }

            /**
             * <p>The period offset of the root node. The root node does not use an offset. You do not need to specify this parameter.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder periodOffset(Integer periodOffset) {
                this.periodOffset = periodOffset;
                return this;
            }

            public DependencyPeriod build() {
                return new DependencyPeriod(this);
            } 

        } 

    }
    /**
     * 
     * {@link ParseLogicalTableDependencyResponseBody} extends {@link TeaModel}
     *
     * <p>ParseLogicalTableDependencyResponseBody</p>
     */
    public static class RootNode extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AddManually")
        private Boolean addManually;

        @com.aliyun.core.annotation.NameInMap("AutoParse")
        private Boolean autoParse;

        @com.aliyun.core.annotation.NameInMap("BizType")
        private String bizType;

        @com.aliyun.core.annotation.NameInMap("DependFields")
        private java.util.List<String> dependFields;

        @com.aliyun.core.annotation.NameInMap("DependencyPeriod")
        private DependencyPeriod dependencyPeriod;

        @com.aliyun.core.annotation.NameInMap("DependencyStrategy")
        private String dependencyStrategy;

        @com.aliyun.core.annotation.NameInMap("EdgeDependencyStrategy")
        private String edgeDependencyStrategy;

        @com.aliyun.core.annotation.NameInMap("EffectFields")
        private java.util.List<String> effectFields;

        @com.aliyun.core.annotation.NameInMap("NodeId")
        private String nodeId;

        @com.aliyun.core.annotation.NameInMap("NodeName")
        private String nodeName;

        @com.aliyun.core.annotation.NameInMap("NodeOutputName")
        private String nodeOutputName;

        @com.aliyun.core.annotation.NameInMap("NodeOutputTableName")
        private String nodeOutputTableName;

        @com.aliyun.core.annotation.NameInMap("NodeType")
        private String nodeType;

        @com.aliyun.core.annotation.NameInMap("SelfDepend")
        private Boolean selfDepend;

        @com.aliyun.core.annotation.NameInMap("Valid")
        private Boolean valid;

        private RootNode(Builder builder) {
            this.addManually = builder.addManually;
            this.autoParse = builder.autoParse;
            this.bizType = builder.bizType;
            this.dependFields = builder.dependFields;
            this.dependencyPeriod = builder.dependencyPeriod;
            this.dependencyStrategy = builder.dependencyStrategy;
            this.edgeDependencyStrategy = builder.edgeDependencyStrategy;
            this.effectFields = builder.effectFields;
            this.nodeId = builder.nodeId;
            this.nodeName = builder.nodeName;
            this.nodeOutputName = builder.nodeOutputName;
            this.nodeOutputTableName = builder.nodeOutputTableName;
            this.nodeType = builder.nodeType;
            this.selfDepend = builder.selfDepend;
            this.valid = builder.valid;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RootNode create() {
            return builder().build();
        }

        /**
         * @return addManually
         */
        public Boolean getAddManually() {
            return this.addManually;
        }

        /**
         * @return autoParse
         */
        public Boolean getAutoParse() {
            return this.autoParse;
        }

        /**
         * @return bizType
         */
        public String getBizType() {
            return this.bizType;
        }

        /**
         * @return dependFields
         */
        public java.util.List<String> getDependFields() {
            return this.dependFields;
        }

        /**
         * @return dependencyPeriod
         */
        public DependencyPeriod getDependencyPeriod() {
            return this.dependencyPeriod;
        }

        /**
         * @return dependencyStrategy
         */
        public String getDependencyStrategy() {
            return this.dependencyStrategy;
        }

        /**
         * @return edgeDependencyStrategy
         */
        public String getEdgeDependencyStrategy() {
            return this.edgeDependencyStrategy;
        }

        /**
         * @return effectFields
         */
        public java.util.List<String> getEffectFields() {
            return this.effectFields;
        }

        /**
         * @return nodeId
         */
        public String getNodeId() {
            return this.nodeId;
        }

        /**
         * @return nodeName
         */
        public String getNodeName() {
            return this.nodeName;
        }

        /**
         * @return nodeOutputName
         */
        public String getNodeOutputName() {
            return this.nodeOutputName;
        }

        /**
         * @return nodeOutputTableName
         */
        public String getNodeOutputTableName() {
            return this.nodeOutputTableName;
        }

        /**
         * @return nodeType
         */
        public String getNodeType() {
            return this.nodeType;
        }

        /**
         * @return selfDepend
         */
        public Boolean getSelfDepend() {
            return this.selfDepend;
        }

        /**
         * @return valid
         */
        public Boolean getValid() {
            return this.valid;
        }

        public static final class Builder {
            private Boolean addManually; 
            private Boolean autoParse; 
            private String bizType; 
            private java.util.List<String> dependFields; 
            private DependencyPeriod dependencyPeriod; 
            private String dependencyStrategy; 
            private String edgeDependencyStrategy; 
            private java.util.List<String> effectFields; 
            private String nodeId; 
            private String nodeName; 
            private String nodeOutputName; 
            private String nodeOutputTableName; 
            private String nodeType; 
            private Boolean selfDepend; 
            private Boolean valid; 

            private Builder() {
            } 

            private Builder(RootNode model) {
                this.addManually = model.addManually;
                this.autoParse = model.autoParse;
                this.bizType = model.bizType;
                this.dependFields = model.dependFields;
                this.dependencyPeriod = model.dependencyPeriod;
                this.dependencyStrategy = model.dependencyStrategy;
                this.edgeDependencyStrategy = model.edgeDependencyStrategy;
                this.effectFields = model.effectFields;
                this.nodeId = model.nodeId;
                this.nodeName = model.nodeName;
                this.nodeOutputName = model.nodeOutputName;
                this.nodeOutputTableName = model.nodeOutputTableName;
                this.nodeType = model.nodeType;
                this.selfDepend = model.selfDepend;
                this.valid = model.valid;
            } 

            /**
             * <p>Fixed to false. To add a root dependency, place the entire RootNode into the upstream array.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder addManually(Boolean addManually) {
                this.addManually = addManually;
                return this;
            }

            /**
             * <p>Fixed to false. The root node is added by the caller as needed.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder autoParse(Boolean autoParse) {
                this.autoParse = autoParse;
                return this;
            }

            /**
             * <p>The business type of the root node. The root node is provided by the scheduling system. Retain the returned business type. You do not need to select it.</p>
             * 
             * <strong>example:</strong>
             * <p>SCRIPT</p>
             */
            public Builder bizType(String bizType) {
                this.bizType = bizType;
                return this;
            }

            /**
             * <p>The dependent fields of the root node. You do not need to specify source fields for the root node. Retain the returned value.</p>
             */
            public Builder dependFields(java.util.List<String> dependFields) {
                this.dependFields = dependFields;
                return this;
            }

            /**
             * <p>The dependency period of the root node. The root node depends on the current period. Use the returned object directly.</p>
             */
            public Builder dependencyPeriod(DependencyPeriod dependencyPeriod) {
                this.dependencyPeriod = dependencyPeriod;
                return this;
            }

            /**
             * <p>The dependency strategy of the root node. The value is fixed to LAST, which indicates the last instance.</p>
             * 
             * <strong>example:</strong>
             * <p>LAST</p>
             */
            public Builder dependencyStrategy(String dependencyStrategy) {
                this.dependencyStrategy = dependencyStrategy;
                return this;
            }

            /**
             * <p>The edge dependency strategy of the root node. The value is fixed to ALL_SUCCESS.</p>
             * 
             * <strong>example:</strong>
             * <p>ALL_SUCCESS</p>
             */
            public Builder edgeDependencyStrategy(String edgeDependencyStrategy) {
                this.edgeDependencyStrategy = edgeDependencyStrategy;
                return this;
            }

            /**
             * <p>The affected fields of the root node. When adding a root node, this parameter applies to all non-partition fields of the current table by default.</p>
             */
            public Builder effectFields(java.util.List<String> effectFields) {
                this.effectFields = effectFields;
                return this;
            }

            /**
             * <p>The ID of the root node available for the current project. Retain the original value when adding a root node.</p>
             * 
             * <strong>example:</strong>
             * <p>n_8189818084404887553</p>
             */
            public Builder nodeId(String nodeId) {
                this.nodeId = nodeId;
                return this;
            }

            /**
             * <p>The display name of the root node.</p>
             * 
             * <strong>example:</strong>
             * <p>virtual_root_node_8189818084404887552</p>
             */
            public Builder nodeName(String nodeName) {
                this.nodeName = nodeName;
                return this;
            }

            /**
             * <p>The scheduling output name of the root node. Retain the original value when adding a root node.</p>
             * 
             * <strong>example:</strong>
             * <p>virtual_root_node_8189818084404887552</p>
             */
            public Builder nodeOutputName(String nodeOutputName) {
                this.nodeOutputName = nodeOutputName;
                return this;
            }

            /**
             * <p>The output table name of the root node. The root node does not correspond to a source table. This parameter is empty.</p>
             * 
             * <strong>example:</strong>
             * <p>t_test</p>
             */
            public Builder nodeOutputTableName(String nodeOutputTableName) {
                this.nodeOutputTableName = nodeOutputTableName;
                return this;
            }

            /**
             * <p>The scheduling node type identifier of the root node. Retain the returned value.</p>
             * 
             * <strong>example:</strong>
             * <p>DATA_PROCESS</p>
             */
            public Builder nodeType(String nodeType) {
                this.nodeType = nodeType;
                return this;
            }

            /**
             * <p>Fixed to false. The root node is not the table itself.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder selfDepend(Boolean selfDepend) {
                this.selfDepend = selfDepend;
                return this;
            }

            /**
             * <p>True when a root node is returned. The RootNode is empty when no available root node exists.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder valid(Boolean valid) {
                this.valid = valid;
                return this;
            }

            public RootNode build() {
                return new RootNode(this);
            } 

        } 

    }
    /**
     * 
     * {@link ParseLogicalTableDependencyResponseBody} extends {@link TeaModel}
     *
     * <p>ParseLogicalTableDependencyResponseBody</p>
     */
    public static class UpstreamNodesDependencyPeriod extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DependencyPeriodType")
        private String dependencyPeriodType;

        @com.aliyun.core.annotation.NameInMap("PeriodOffset")
        private Integer periodOffset;

        private UpstreamNodesDependencyPeriod(Builder builder) {
            this.dependencyPeriodType = builder.dependencyPeriodType;
            this.periodOffset = builder.periodOffset;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static UpstreamNodesDependencyPeriod create() {
            return builder().build();
        }

        /**
         * @return dependencyPeriodType
         */
        public String getDependencyPeriodType() {
            return this.dependencyPeriodType;
        }

        /**
         * @return periodOffset
         */
        public Integer getPeriodOffset() {
            return this.periodOffset;
        }

        public static final class Builder {
            private String dependencyPeriodType; 
            private Integer periodOffset; 

            private Builder() {
            } 

            private Builder(UpstreamNodesDependencyPeriod model) {
                this.dependencyPeriodType = model.dependencyPeriodType;
                this.periodOffset = model.periodOffset;
            } 

            /**
             * <p>The time range of the dependency. Valid values:</p>
             * <ul>
             * <li>CURRENT_PERIOD: current day.</li>
             * <li>LAST_PERIOD: previous day.</li>
             * <li>LAST_N_PERIOD: previous N days.</li>
             * <li>LAST_24_HOUR: 24 hours before the scheduled run.
             * Save the configuration based on the returned value.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>CURRENT_PERIOD</p>
             */
            public Builder dependencyPeriodType(String dependencyPeriodType) {
                this.dependencyPeriodType = dependencyPeriodType;
                return this;
            }

            /**
             * <p>The number of days to offset backward. This parameter is only used when DependencyPeriodType is set to LAST_N_PERIOD.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder periodOffset(Integer periodOffset) {
                this.periodOffset = periodOffset;
                return this;
            }

            public UpstreamNodesDependencyPeriod build() {
                return new UpstreamNodesDependencyPeriod(this);
            } 

        } 

    }
    /**
     * 
     * {@link ParseLogicalTableDependencyResponseBody} extends {@link TeaModel}
     *
     * <p>ParseLogicalTableDependencyResponseBody</p>
     */
    public static class UpstreamNodes extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AddManually")
        private Boolean addManually;

        @com.aliyun.core.annotation.NameInMap("AutoParse")
        private Boolean autoParse;

        @com.aliyun.core.annotation.NameInMap("BizType")
        private String bizType;

        @com.aliyun.core.annotation.NameInMap("DependFields")
        private java.util.List<String> dependFields;

        @com.aliyun.core.annotation.NameInMap("DependencyPeriod")
        private UpstreamNodesDependencyPeriod dependencyPeriod;

        @com.aliyun.core.annotation.NameInMap("DependencyStrategy")
        private String dependencyStrategy;

        @com.aliyun.core.annotation.NameInMap("EdgeDependencyStrategy")
        private String edgeDependencyStrategy;

        @com.aliyun.core.annotation.NameInMap("EffectFields")
        private java.util.List<String> effectFields;

        @com.aliyun.core.annotation.NameInMap("NodeId")
        private String nodeId;

        @com.aliyun.core.annotation.NameInMap("NodeName")
        private String nodeName;

        @com.aliyun.core.annotation.NameInMap("NodeOutputName")
        private String nodeOutputName;

        @com.aliyun.core.annotation.NameInMap("NodeOutputTableName")
        private String nodeOutputTableName;

        @com.aliyun.core.annotation.NameInMap("NodeType")
        private String nodeType;

        @com.aliyun.core.annotation.NameInMap("SelfDepend")
        private Boolean selfDepend;

        @com.aliyun.core.annotation.NameInMap("Valid")
        private Boolean valid;

        private UpstreamNodes(Builder builder) {
            this.addManually = builder.addManually;
            this.autoParse = builder.autoParse;
            this.bizType = builder.bizType;
            this.dependFields = builder.dependFields;
            this.dependencyPeriod = builder.dependencyPeriod;
            this.dependencyStrategy = builder.dependencyStrategy;
            this.edgeDependencyStrategy = builder.edgeDependencyStrategy;
            this.effectFields = builder.effectFields;
            this.nodeId = builder.nodeId;
            this.nodeName = builder.nodeName;
            this.nodeOutputName = builder.nodeOutputName;
            this.nodeOutputTableName = builder.nodeOutputTableName;
            this.nodeType = builder.nodeType;
            this.selfDepend = builder.selfDepend;
            this.valid = builder.valid;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static UpstreamNodes create() {
            return builder().build();
        }

        /**
         * @return addManually
         */
        public Boolean getAddManually() {
            return this.addManually;
        }

        /**
         * @return autoParse
         */
        public Boolean getAutoParse() {
            return this.autoParse;
        }

        /**
         * @return bizType
         */
        public String getBizType() {
            return this.bizType;
        }

        /**
         * @return dependFields
         */
        public java.util.List<String> getDependFields() {
            return this.dependFields;
        }

        /**
         * @return dependencyPeriod
         */
        public UpstreamNodesDependencyPeriod getDependencyPeriod() {
            return this.dependencyPeriod;
        }

        /**
         * @return dependencyStrategy
         */
        public String getDependencyStrategy() {
            return this.dependencyStrategy;
        }

        /**
         * @return edgeDependencyStrategy
         */
        public String getEdgeDependencyStrategy() {
            return this.edgeDependencyStrategy;
        }

        /**
         * @return effectFields
         */
        public java.util.List<String> getEffectFields() {
            return this.effectFields;
        }

        /**
         * @return nodeId
         */
        public String getNodeId() {
            return this.nodeId;
        }

        /**
         * @return nodeName
         */
        public String getNodeName() {
            return this.nodeName;
        }

        /**
         * @return nodeOutputName
         */
        public String getNodeOutputName() {
            return this.nodeOutputName;
        }

        /**
         * @return nodeOutputTableName
         */
        public String getNodeOutputTableName() {
            return this.nodeOutputTableName;
        }

        /**
         * @return nodeType
         */
        public String getNodeType() {
            return this.nodeType;
        }

        /**
         * @return selfDepend
         */
        public Boolean getSelfDepend() {
            return this.selfDepend;
        }

        /**
         * @return valid
         */
        public Boolean getValid() {
            return this.valid;
        }

        public static final class Builder {
            private Boolean addManually; 
            private Boolean autoParse; 
            private String bizType; 
            private java.util.List<String> dependFields; 
            private UpstreamNodesDependencyPeriod dependencyPeriod; 
            private String dependencyStrategy; 
            private String edgeDependencyStrategy; 
            private java.util.List<String> effectFields; 
            private String nodeId; 
            private String nodeName; 
            private String nodeOutputName; 
            private String nodeOutputTableName; 
            private String nodeType; 
            private Boolean selfDepend; 
            private Boolean valid; 

            private Builder() {
            } 

            private Builder(UpstreamNodes model) {
                this.addManually = model.addManually;
                this.autoParse = model.autoParse;
                this.bizType = model.bizType;
                this.dependFields = model.dependFields;
                this.dependencyPeriod = model.dependencyPeriod;
                this.dependencyStrategy = model.dependencyStrategy;
                this.edgeDependencyStrategy = model.edgeDependencyStrategy;
                this.effectFields = model.effectFields;
                this.nodeId = model.nodeId;
                this.nodeName = model.nodeName;
                this.nodeOutputName = model.nodeOutputName;
                this.nodeOutputTableName = model.nodeOutputTableName;
                this.nodeType = model.nodeType;
                this.selfDepend = model.selfDepend;
                this.valid = model.valid;
            } 

            /**
             * <p>Indicates whether you need to manually add the output task. If this parameter is set to true and NodeId is missing, retain the source table name and verify the upstream node. This parameter can be omitted when manually associating a node by a known NodeId.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder addManually(Boolean addManually) {
                this.addManually = addManually;
                return this;
            }

            /**
             * <p>Indicates whether the dependency is obtained from automatic parsing. Retain the original value when reusing the result. This parameter can be omitted when manually specifying NodeId, and the default value is false. If NodeId is not specified, the default value is true.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder autoParse(Boolean autoParse) {
                this.autoParse = autoParse;
                return this;
            }

            /**
             * <p>The business type of the node. Valid values:</p>
             * <ul>
             * <li>SCRIPT: script node.</li>
             * <li>LOGICAL_TABLE: logical table node.
             * This parameter can be omitted when you manually specify NodeId. If you specify this parameter, the value must match the actual type of the node.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>LOGICAL_TABLE</p>
             */
            public Builder bizType(String bizType) {
                this.bizType = bizType;
                return this;
            }

            /**
             * <p>The array of upstream field names that the current node depends on. This parameter can be an empty array if the dependency is only on the table. When you specify this parameter, the field names cannot be blank.</p>
             */
            public Builder dependFields(java.util.List<String> dependFields) {
                this.dependFields = dependFields;
                return this;
            }

            /**
             * <p>The scheduling period of the upstream instance that the current node depends on. If this parameter is omitted, the value is populated based on the scheduling configuration. If you specify this parameter, you must specify DependencyPeriodType. A manual self-dependency cannot point to the current period.</p>
             */
            public Builder dependencyPeriod(UpstreamNodesDependencyPeriod dependencyPeriod) {
                this.dependencyPeriod = dependencyPeriod;
                return this;
            }

            /**
             * <p>The instance selection strategy for automatic parsing. Valid values:</p>
             * <ul>
             * <li>ALL: all instances.</li>
             * <li>FIRST: first instance.</li>
             * <li>LAST: last instance.</li>
             * <li>NEAR: nearest instance that is not earlier than the downstream instance.</li>
             * <li>NEAR_LAST: nearest instance that is not later than the downstream instance.
             * Retain the returned value when saving.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>LAST</p>
             */
            public Builder dependencyStrategy(String dependencyStrategy) {
                this.dependencyStrategy = dependencyStrategy;
                return this;
            }

            /**
             * <p>The edge dependency strategy. By default, ALL_SUCCESS is returned when automatic parsing matches a node. This parameter can be empty if no scheduling configuration is parsed.</p>
             * 
             * <strong>example:</strong>
             * <p>ALL_SUCCESS</p>
             */
            public Builder edgeDependencyStrategy(String edgeDependencyStrategy) {
                this.edgeDependencyStrategy = edgeDependencyStrategy;
                return this;
            }

            /**
             * <p>The array of current table field names affected by this dependency. If this parameter is omitted when manually adding a dependency, all non-partition fields of the current table are affected. The array elements cannot be blank strings.</p>
             */
            public Builder effectFields(java.util.List<String> effectFields) {
                this.effectFields = effectFields;
                return this;
            }

            /**
             * <p>The string ID of the scheduling node. Specify this parameter when manually adding an upstream node. You can use the parsing result or RootNode.NodeId. This parameter can be empty if the output node cannot be parsed. In this case, you must set AddManually to true and specify a non-empty NodeOutputTableName.</p>
             * 
             * <strong>example:</strong>
             * <p>n_8643256061233201154</p>
             */
            public Builder nodeId(String nodeId) {
                this.nodeId = nodeId;
                return this;
            }

            /**
             * <p>The name of the scheduling node, which is used for display and dependency troubleshooting. This parameter can be omitted for manual entry. Do not use the node name instead of NodeId.</p>
             * 
             * <strong>example:</strong>
             * <p>fct_c21c3ac0af</p>
             */
            public Builder nodeName(String nodeName) {
                this.nodeName = nodeName;
                return this;
            }

            /**
             * <p>The scheduling output name of the node. Retain this value when reusing the parsing result. This parameter can be omitted when manually associating a node by NodeId.</p>
             * 
             * <strong>example:</strong>
             * <p>ld_odps_vvp.fct_c21c3ac0af</p>
             */
            public Builder nodeOutputName(String nodeOutputName) {
                this.nodeOutputName = nodeOutputName;
                return this;
            }

            /**
             * <p>The name of the table generated by the node. For a logical table node, this parameter must specify a single table in the format of Database name.Table name. Do not concatenate multiple tables with commas. This parameter is required if the node ID is not parsed.</p>
             * 
             * <strong>example:</strong>
             * <p>ld_odps_vvp.fct_c21c3ac0af</p>
             */
            public Builder nodeOutputTableName(String nodeOutputTableName) {
                this.nodeOutputTableName = nodeOutputTableName;
                return this;
            }

            /**
             * <p>The node type identifier provided by the scheduling system, which varies based on the specific task type. When manually associating a node, you only need to pass NodeId. You do not need to specify the type.</p>
             * 
             * <strong>example:</strong>
             * <p>BBOX_LOGIC_TABLE_NODE</p>
             */
            public Builder nodeType(String nodeType) {
                this.nodeType = nodeType;
                return this;
            }

            /**
             * <p>Indicates whether the node depends on the current table itself. If you manually set this parameter to true, NodeId must be the output node of the current table, and CURRENT_PERIOD cannot be used. This parameter can be omitted for common external dependencies.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder selfDepend(Boolean selfDepend) {
                this.selfDepend = selfDepend;
                return this;
            }

            /**
             * <p>Indicates whether the dependency is valid. If this parameter is omitted during saving, the default value is true. If the parsing result is false, check the node first. You cannot fix a missing upstream dependency by only modifying this flag.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder valid(Boolean valid) {
                this.valid = valid;
                return this;
            }

            public UpstreamNodes build() {
                return new UpstreamNodes(this);
            } 

        } 

    }
    /**
     * 
     * {@link ParseLogicalTableDependencyResponseBody} extends {@link TeaModel}
     *
     * <p>ParseLogicalTableDependencyResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("RootNode")
        private RootNode rootNode;

        @com.aliyun.core.annotation.NameInMap("UpstreamNodes")
        private java.util.List<UpstreamNodes> upstreamNodes;

        private Data(Builder builder) {
            this.rootNode = builder.rootNode;
            this.upstreamNodes = builder.upstreamNodes;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return rootNode
         */
        public RootNode getRootNode() {
            return this.rootNode;
        }

        /**
         * @return upstreamNodes
         */
        public java.util.List<UpstreamNodes> getUpstreamNodes() {
            return this.upstreamNodes;
        }

        public static final class Builder {
            private RootNode rootNode; 
            private java.util.List<UpstreamNodes> upstreamNodes; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.rootNode = model.rootNode;
                this.upstreamNodes = model.upstreamNodes;
            } 

            /**
             * <p>The root node object of the current project. This parameter can be empty. If you need to add a root node, place this object in an array and pass it to Command.Schedule.UpstreamNodes. Do not pass a single object directly.</p>
             */
            public Builder rootNode(RootNode rootNode) {
                this.rootNode = rootNode;
                return this;
            }

            /**
             * <p>The array of upstream dependencies obtained from parsing. The root node is not automatically added. After confirmation, pass the entire array to Command.Schedule.UpstreamNodes. Passing an empty array directly clears existing dependencies.</p>
             */
            public Builder upstreamNodes(java.util.List<UpstreamNodes> upstreamNodes) {
                this.upstreamNodes = upstreamNodes;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
