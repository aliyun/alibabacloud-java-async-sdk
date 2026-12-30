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
 * {@link UpdatePipelineIncrementallyByAsyncRequest} extends {@link RequestModel}
 *
 * <p>UpdatePipelineIncrementallyByAsyncRequest</p>
 */
public class UpdatePipelineIncrementallyByAsyncRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Context")
    @com.aliyun.core.annotation.Validation(required = true)
    private Context context;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OpTenantId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long opTenantId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OpUserId")
    private String opUserId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("UpdateCommand")
    @com.aliyun.core.annotation.Validation(required = true)
    private UpdateCommand updateCommand;

    private UpdatePipelineIncrementallyByAsyncRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.context = builder.context;
        this.opTenantId = builder.opTenantId;
        this.opUserId = builder.opUserId;
        this.updateCommand = builder.updateCommand;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdatePipelineIncrementallyByAsyncRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return context
     */
    public Context getContext() {
        return this.context;
    }

    /**
     * @return opTenantId
     */
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    /**
     * @return opUserId
     */
    public String getOpUserId() {
        return this.opUserId;
    }

    /**
     * @return updateCommand
     */
    public UpdateCommand getUpdateCommand() {
        return this.updateCommand;
    }

    public static final class Builder extends Request.Builder<UpdatePipelineIncrementallyByAsyncRequest, Builder> {
        private String regionId; 
        private Context context; 
        private Long opTenantId; 
        private String opUserId; 
        private UpdateCommand updateCommand; 

        private Builder() {
            super();
        } 

        private Builder(UpdatePipelineIncrementallyByAsyncRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.context = request.context;
            this.opTenantId = request.opTenantId;
            this.opUserId = request.opUserId;
            this.updateCommand = request.updateCommand;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The request context information.</p>
         * <p>This parameter is required.</p>
         */
        public Builder context(Context context) {
            String contextShrink = shrink(context, "Context", "json");
            this.putBodyParameter("Context", contextShrink);
            this.context = context;
            return this;
        }

        /**
         * <p>The tenant ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>30001011</p>
         */
        public Builder opTenantId(Long opTenantId) {
            this.putQueryParameter("OpTenantId", opTenantId);
            this.opTenantId = opTenantId;
            return this;
        }

        /**
         * <p>The ID of the user who performs the operation.</p>
         * 
         * <strong>example:</strong>
         * <p>30001011</p>
         */
        public Builder opUserId(String opUserId) {
            this.putQueryParameter("OpUserId", opUserId);
            this.opUserId = opUserId;
            return this;
        }

        /**
         * <p>Specifies the existing task and the content to be updated. Provide at least one actual change. Configurations that are not passed retain their original values.</p>
         * <p>This parameter is required.</p>
         */
        public Builder updateCommand(UpdateCommand updateCommand) {
            String updateCommandShrink = shrink(updateCommand, "UpdateCommand", "json");
            this.putBodyParameter("UpdateCommand", updateCommandShrink);
            this.updateCommand = updateCommand;
            return this;
        }

        @Override
        public UpdatePipelineIncrementallyByAsyncRequest build() {
            return new UpdatePipelineIncrementallyByAsyncRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdatePipelineIncrementallyByAsyncRequest} extends {@link TeaModel}
     *
     * <p>UpdatePipelineIncrementallyByAsyncRequest</p>
     */
    public static class Context extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Env")
        @com.aliyun.core.annotation.Validation(required = true)
        private String env;

        @com.aliyun.core.annotation.NameInMap("ProjectId")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long projectId;

        private Context(Builder builder) {
            this.env = builder.env;
            this.projectId = builder.projectId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Context create() {
            return builder().build();
        }

        /**
         * @return env
         */
        public String getEnv() {
            return this.env;
        }

        /**
         * @return projectId
         */
        public Long getProjectId() {
            return this.projectId;
        }

        public static final class Builder {
            private String env; 
            private Long projectId; 

            private Builder() {
            } 

            private Builder(Context model) {
                this.env = model.env;
                this.projectId = model.projectId;
            } 

            /**
             * <p>The current operation environment. Valid values: DEV for the development environment, and PROD for the production environment.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>DEV</p>
             */
            public Builder env(String env) {
                this.env = env;
                return this;
            }

            /**
             * <p>The ID of the project to which the task to be operated belongs. Workflows only support BASIC projects.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>123</p>
             */
            public Builder projectId(Long projectId) {
                this.projectId = projectId;
                return this;
            }

            public Context build() {
                return new Context(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdatePipelineIncrementallyByAsyncRequest} extends {@link TeaModel}
     *
     * <p>UpdatePipelineIncrementallyByAsyncRequest</p>
     */
    public static class NodeInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Directory")
        private String directory;

        @com.aliyun.core.annotation.NameInMap("FileId")
        private Long fileId;

        @com.aliyun.core.annotation.NameInMap("NodeId")
        private String nodeId;

        @com.aliyun.core.annotation.NameInMap("NodeName")
        private String nodeName;

        @com.aliyun.core.annotation.NameInMap("PipelineId")
        private Long pipelineId;

        private NodeInfo(Builder builder) {
            this.directory = builder.directory;
            this.fileId = builder.fileId;
            this.nodeId = builder.nodeId;
            this.nodeName = builder.nodeName;
            this.pipelineId = builder.pipelineId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NodeInfo create() {
            return builder().build();
        }

        /**
         * @return directory
         */
        public String getDirectory() {
            return this.directory;
        }

        /**
         * @return fileId
         */
        public Long getFileId() {
            return this.fileId;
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
         * @return pipelineId
         */
        public Long getPipelineId() {
            return this.pipelineId;
        }

        public static final class Builder {
            private String directory; 
            private Long fileId; 
            private String nodeId; 
            private String nodeName; 
            private Long pipelineId; 

            private Builder() {
            } 

            private Builder(NodeInfo model) {
                this.directory = model.directory;
                this.fileId = model.fileId;
                this.nodeId = model.nodeId;
                this.nodeName = model.nodeName;
                this.pipelineId = model.pipelineId;
            } 

            /**
             * <p>The existing directory path to which the task is to be moved, such as /orders. If this parameter is not passed, the original directory is retained. You cannot pass an empty string. When you only move the task, specify one task identifier and Directory in NodeInfo. You can rename the task, modify the configuration, or submit the task at the same time. The system saves or submits the changes first, and then moves the task after success. If the move fails, the saved or submitted changes are not rolled back.</p>
             * 
             * <strong>example:</strong>
             * <p>/orders</p>
             */
            public Builder directory(String directory) {
                this.directory = directory;
                return this;
            }

            /**
             * <p>The file ID corresponding to the task. This parameter is mutually exclusive with the other two task identifiers. Pass only one of the three.</p>
             * 
             * <strong>example:</strong>
             * <p>23456</p>
             */
            public Builder fileId(Long fileId) {
                this.fileId = fileId;
                return this;
            }

            /**
             * <p>The scheduling node ID corresponding to the task. This parameter is mutually exclusive with the other two task identifiers. Pass only one of the three.</p>
             * 
             * <strong>example:</strong>
             * <p>n_12345</p>
             */
            public Builder nodeId(String nodeId) {
                this.nodeId = nodeId;
                return this;
            }

            /**
             * <p>The new name of the task. Omit this parameter if you do not change the name. You cannot pass an empty string.</p>
             * 
             * <strong>example:</strong>
             * <p>orders_daily</p>
             */
            public Builder nodeName(String nodeName) {
                this.nodeName = nodeName;
                return this;
            }

            /**
             * <p>The pipeline ID of the task. This parameter is mutually exclusive with the other two task identifiers. Pass only one of the three.</p>
             * 
             * <strong>example:</strong>
             * <p>12345</p>
             */
            public Builder pipelineId(Long pipelineId) {
                this.pipelineId = pipelineId;
                return this;
            }

            public NodeInfo build() {
                return new NodeInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdatePipelineIncrementallyByAsyncRequest} extends {@link TeaModel}
     *
     * <p>UpdatePipelineIncrementallyByAsyncRequest</p>
     */
    public static class Hops extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("SendTo")
        private Boolean sendTo;

        @com.aliyun.core.annotation.NameInMap("Source")
        private String source;

        @com.aliyun.core.annotation.NameInMap("Target")
        private String target;

        private Hops(Builder builder) {
            this.sendTo = builder.sendTo;
            this.source = builder.source;
            this.target = builder.target;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Hops create() {
            return builder().build();
        }

        /**
         * @return sendTo
         */
        public Boolean getSendTo() {
            return this.sendTo;
        }

        /**
         * @return source
         */
        public String getSource() {
            return this.source;
        }

        /**
         * @return target
         */
        public String getTarget() {
            return this.target;
        }

        public static final class Builder {
            private Boolean sendTo; 
            private String source; 
            private String target; 

            private Builder() {
            } 

            private Builder(Hops model) {
                this.sendTo = model.sendTo;
                this.source = model.source;
                this.target = model.target;
            } 

            /**
             * <p>Used only for conditional distribution components. Fill in true for the hop taken when the condition is met, and false for the hop taken when the condition is not met. This parameter can be omitted for workflows.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder sendTo(Boolean sendTo) {
                this.sendTo = sendTo;
                return this;
            }

            /**
             * <p>The start point of the hop. Fill in the StepName of the upstream step.</p>
             * 
             * <strong>example:</strong>
             * <p>read_orders</p>
             */
            public Builder source(String source) {
                this.source = source;
                return this;
            }

            /**
             * <p>The end point of the hop. Fill in the StepName of the downstream step.</p>
             * 
             * <strong>example:</strong>
             * <p>write_orders</p>
             */
            public Builder target(String target) {
                this.target = target;
                return this;
            }

            public Hops build() {
                return new Hops(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdatePipelineIncrementallyByAsyncRequest} extends {@link TeaModel}
     *
     * <p>UpdatePipelineIncrementallyByAsyncRequest</p>
     */
    public static class Steps extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("IsDistribute")
        private Boolean isDistribute;

        @com.aliyun.core.annotation.NameInMap("Key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("PluginConfig")
        private String pluginConfig;

        @com.aliyun.core.annotation.NameInMap("StepName")
        private String stepName;

        @com.aliyun.core.annotation.NameInMap("StepType")
        private String stepType;

        private Steps(Builder builder) {
            this.isDistribute = builder.isDistribute;
            this.key = builder.key;
            this.pluginConfig = builder.pluginConfig;
            this.stepName = builder.stepName;
            this.stepType = builder.stepType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Steps create() {
            return builder().build();
        }

        /**
         * @return isDistribute
         */
        public Boolean getIsDistribute() {
            return this.isDistribute;
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        /**
         * @return pluginConfig
         */
        public String getPluginConfig() {
            return this.pluginConfig;
        }

        /**
         * @return stepName
         */
        public String getStepName() {
            return this.stepName;
        }

        /**
         * @return stepType
         */
        public String getStepType() {
            return this.stepType;
        }

        public static final class Builder {
            private Boolean isDistribute; 
            private String key; 
            private String pluginConfig; 
            private String stepName; 
            private String stepType; 

            private Builder() {
            } 

            private Builder(Steps model) {
                this.isDistribute = model.isDistribute;
                this.key = model.key;
                this.pluginConfig = model.pluginConfig;
                this.stepName = model.stepName;
                this.stepType = model.stepType;
            } 

            /**
             * <p>The data distribution method when there are multiple downstream nodes. A value of true indicates round-robin distribution, and false indicates sending all data to each downstream node. For example, if 100 data records are distributed to two downstream nodes, the former receives 50 records each, and the latter receives 100 records each. Default value: true. This parameter can be omitted for workflows.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isDistribute(Boolean isDistribute) {
                this.isDistribute = isDistribute;
                return this;
            }

            /**
             * <p>The plugin identifier of the component or operator, which is obtained from com.alibaba.dataphin.pipeline.common.facade.openapi.model.plugin.OABasePluginConfig#stepKey(). For example, fill in mysqlinput for MySQL input and input for StepType. Fill in chinese_conversion for traditional and simplified Chinese conversion and text for StepType.</p>
             * 
             * <strong>example:</strong>
             * <p>mysqlinput</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The complete configuration corresponding to Key, in the format of a JSON object string. For Java, refer to the specific subclass of com.alibaba.dataphin.pipeline.common.facade.openapi.model.plugin.OABasePluginConfig, and call toJsonString() after filling in the configuration. For MySQL input, use com.alibaba.dataphin.pipeline.common.facade.openapi.model.plugin.input.OAMysqlInputConfig, and fill in fields such as dsId, tables, and column based on the actual data source. For workflow operators, refer to the corresponding subclass of com.alibaba.dataphin.pipeline.common.facade.openapi.model.plugin.unstructured.BaseOAUnstructuredNeuronConfig.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;column&quot;:[{&quot;name&quot;:&quot;id&quot;,&quot;type&quot;:&quot;BIGINT&quot;}],&quot;dataSourceCategory&quot;:&quot;DATA_SOURCE&quot;,&quot;dsId&quot;:&quot;123&quot;,&quot;multiTable&quot;:false,&quot;prefix&quot;:&quot;orders&quot;,&quot;tables&quot;:[&quot;orders&quot;],&quot;timeZoneFrom&quot;:&quot;datasource&quot;}</p>
             */
            public Builder pluginConfig(String pluginConfig) {
                this.pluginConfig = pluginConfig;
                return this;
            }

            /**
             * <p>The name of the step, which must be unique in the current task regardless of case. The Source and Target of hops both reference the name here.</p>
             * 
             * <strong>example:</strong>
             * <p>read_orders</p>
             */
            public Builder stepName(String stepName) {
                this.stepName = stepName;
                return this;
            }

            /**
             * <p>The type of the step, which is obtained from com.alibaba.dataphin.pipeline.common.facade.openapi.model.plugin.OABasePluginConfig#stepType(). input indicates input, output indicates output, transform indicates transformation, and process indicates flow control. For workflows, fill in the operator type, such as text for text and image for images. For optional types, refer to com.alibaba.dataphin.pipeline.common.facade.openapi.model.OAStepConfig.OAStepType.</p>
             * 
             * <strong>example:</strong>
             * <p>input</p>
             */
            public Builder stepType(String stepType) {
                this.stepType = stepType;
                return this;
            }

            public Steps build() {
                return new Steps(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdatePipelineIncrementallyByAsyncRequest} extends {@link TeaModel}
     *
     * <p>UpdatePipelineIncrementallyByAsyncRequest</p>
     */
    public static class PipelineConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Hops")
        private java.util.List<Hops> hops;

        @com.aliyun.core.annotation.NameInMap("Steps")
        private java.util.List<Steps> steps;

        private PipelineConfig(Builder builder) {
            this.hops = builder.hops;
            this.steps = builder.steps;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PipelineConfig create() {
            return builder().build();
        }

        /**
         * @return hops
         */
        public java.util.List<Hops> getHops() {
            return this.hops;
        }

        /**
         * @return steps
         */
        public java.util.List<Steps> getSteps() {
            return this.steps;
        }

        public static final class Builder {
            private java.util.List<Hops> hops; 
            private java.util.List<Steps> steps; 

            private Builder() {
            } 

            private Builder(PipelineConfig model) {
                this.hops = model.hops;
                this.steps = model.steps;
            } 

            /**
             * <p>The complete list of directed hops. For the structure, refer to com.alibaba.dataphin.pipeline.common.facade.openapi.model.OAHopConfig. Pass an empty array when there are no hops. Each hop must reference two different steps in the current Steps. Hops in the same direction cannot be duplicated.</p>
             */
            public Builder hops(java.util.List<Hops> hops) {
                this.hops = hops;
                return this;
            }

            /**
             * <p>The complete list of steps, which must contain at least one step. Provide StepName, StepType, Key, and PluginConfig for each item. For Java, refer to com.alibaba.dataphin.pipeline.common.facade.openapi.model.OAStepConfig. Call the pluginConfig(OABasePluginConfig) method of its constructor to generate the last three items from the same configuration object.</p>
             */
            public Builder steps(java.util.List<Steps> steps) {
                this.steps = steps;
                return this;
            }

            public PipelineConfig build() {
                return new PipelineConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdatePipelineIncrementallyByAsyncRequest} extends {@link TeaModel}
     *
     * <p>UpdatePipelineIncrementallyByAsyncRequest</p>
     */
    public static class UpdateCommand extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Comment")
        private String comment;

        @com.aliyun.core.annotation.NameInMap("Mode")
        private String mode;

        @com.aliyun.core.annotation.NameInMap("NodeInfo")
        @com.aliyun.core.annotation.Validation(required = true)
        private NodeInfo nodeInfo;

        @com.aliyun.core.annotation.NameInMap("PipelineConfig")
        private PipelineConfig pipelineConfig;

        @com.aliyun.core.annotation.NameInMap("PipelineJson")
        private String pipelineJson;

        @com.aliyun.core.annotation.NameInMap("PipelineType")
        private Integer pipelineType;

        @com.aliyun.core.annotation.NameInMap("ScheduleConfig")
        private String scheduleConfig;

        @com.aliyun.core.annotation.NameInMap("Settings")
        private String settings;

        @com.aliyun.core.annotation.NameInMap("Submit")
        private Boolean submit;

        private UpdateCommand(Builder builder) {
            this.comment = builder.comment;
            this.mode = builder.mode;
            this.nodeInfo = builder.nodeInfo;
            this.pipelineConfig = builder.pipelineConfig;
            this.pipelineJson = builder.pipelineJson;
            this.pipelineType = builder.pipelineType;
            this.scheduleConfig = builder.scheduleConfig;
            this.settings = builder.settings;
            this.submit = builder.submit;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static UpdateCommand create() {
            return builder().build();
        }

        /**
         * @return comment
         */
        public String getComment() {
            return this.comment;
        }

        /**
         * @return mode
         */
        public String getMode() {
            return this.mode;
        }

        /**
         * @return nodeInfo
         */
        public NodeInfo getNodeInfo() {
            return this.nodeInfo;
        }

        /**
         * @return pipelineConfig
         */
        public PipelineConfig getPipelineConfig() {
            return this.pipelineConfig;
        }

        /**
         * @return pipelineJson
         */
        public String getPipelineJson() {
            return this.pipelineJson;
        }

        /**
         * @return pipelineType
         */
        public Integer getPipelineType() {
            return this.pipelineType;
        }

        /**
         * @return scheduleConfig
         */
        public String getScheduleConfig() {
            return this.scheduleConfig;
        }

        /**
         * @return settings
         */
        public String getSettings() {
            return this.settings;
        }

        /**
         * @return submit
         */
        public Boolean getSubmit() {
            return this.submit;
        }

        public static final class Builder {
            private String comment; 
            private String mode; 
            private NodeInfo nodeInfo; 
            private PipelineConfig pipelineConfig; 
            private String pipelineJson; 
            private Integer pipelineType; 
            private String scheduleConfig; 
            private String settings; 
            private Boolean submit; 

            private Builder() {
            } 

            private Builder(UpdateCommand model) {
                this.comment = model.comment;
                this.mode = model.mode;
                this.nodeInfo = model.nodeInfo;
                this.pipelineConfig = model.pipelineConfig;
                this.pipelineJson = model.pipelineJson;
                this.pipelineType = model.pipelineType;
                this.scheduleConfig = model.scheduleConfig;
                this.settings = model.settings;
                this.submit = model.submit;
            } 

            /**
             * <p>The description for this submission. Fill in this parameter when you submit the task.</p>
             * 
             * <strong>example:</strong>
             * <p>Adjust the daily scheduling time to 04:00</p>
             */
            public Builder comment(String comment) {
                this.comment = comment;
                return this;
            }

            /**
             * <p>The current configuration mode of the task. PIPELINE indicates graph mode, and JSON indicates script mode. This parameter is used only for verification. You cannot switch modes.</p>
             * 
             * <strong>example:</strong>
             * <p>PIPELINE</p>
             */
            public Builder mode(String mode) {
                this.mode = mode;
                return this;
            }

            /**
             * <p>Used to locate the task and modify basic information. You must and can only specify one of PipelineId, FileId, and NodeId. You can specify NodeName and Directory at the same time. The Java parameter model is com.alibaba.dataphin.pipeline.common.facade.openapi.model.OANodeIncrementallyInfo.</p>
             * <p>This parameter is required.</p>
             */
            public Builder nodeInfo(NodeInfo nodeInfo) {
                this.nodeInfo = nodeInfo;
                return this;
            }

            /**
             * <p>The complete configuration in graph mode. If this parameter is not passed or both steps and hops are empty, the original graph is retained. As long as steps or hops are provided, the entire graph is replaced. Provide all the steps and hops to be retained at the same time. The Java model is com.alibaba.dataphin.pipeline.common.facade.openapi.model.OAPipelineConfig.</p>
             */
            public Builder pipelineConfig(PipelineConfig pipelineConfig) {
                this.pipelineConfig = pipelineConfig;
                return this;
            }

            /**
             * <p>Applicable only to integration pipelines in script mode. For workflows, use PipelineConfig. The complete JSON script string in script mode. It must contain the steps and order.hops arrays. After it is passed, the original script is replaced. You cannot pass a non-empty PipelineConfig at the same time.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;steps&quot;:[{&quot;name&quot;:&quot;read_orders&quot;,&quot;category&quot;:&quot;reader&quot;,&quot;stepType&quot;:&quot;mysql&quot;,&quot;parameter&quot;:{&quot;table&quot;:&quot;orders&quot;,&quot;column&quot;:[&quot;id&quot;]}},{&quot;name&quot;:&quot;write_orders&quot;,&quot;category&quot;:&quot;writer&quot;,&quot;stepType&quot;:&quot;mysql&quot;,&quot;parameter&quot;:{&quot;table&quot;:&quot;orders_copy&quot;,&quot;column&quot;:[&quot;id&quot;]}}],&quot;order&quot;:{&quot;hops&quot;:[{&quot;from&quot;:&quot;read_orders&quot;,&quot;to&quot;:&quot;write_orders&quot;}]}}</p>
             */
            public Builder pipelineJson(String pipelineJson) {
                this.pipelineJson = pipelineJson;
                return this;
            }

            /**
             * <p>Used only to verify the task type. The value must be the same as that of the original task. If this parameter is not passed, the original type is used. A value of 0 indicates offline integration. Values of 14, 15, and 16 indicate offline, real-time, and online workflows, respectively.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder pipelineType(Integer pipelineType) {
                this.pipelineType = pipelineType;
                return this;
            }

            /**
             * <p>The JSON object string for scheduling configuration, where internal key names use lower camel case. For Java, refer to com.alibaba.dataphin.pipeline.common.facade.openapi.model.OAScheduleConfig. Use incrementalBuilder() to set only the items to be changed, and then call build().toJsonString(). The regular builder() may bring in default values. Nested objects are merged by key, arrays are replaced as a whole, and null does not clear the original values. Omit this parameter when scheduling does not need to be modified. An empty object or an object containing only null will cause an error. You can modify only cronExpression within the same cycle. When switching cycles, you must specify both scheduleIntervalType and the matching cronExpression. For field combinations, see the operation description.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;cronExpression&quot;:&quot;0 0 4 * * ?&quot;}</p>
             */
            public Builder scheduleConfig(String scheduleConfig) {
                this.scheduleConfig = scheduleConfig;
                return this;
            }

            /**
             * <p>The JSON object string for runtime settings. For Java, refer to com.alibaba.dataphin.pipeline.common.facade.openapi.model.OAPipelineSetting. speed.concurrent is the concurrency. requiredResource.cpus and requiredResource.memoryInMb are the number of CPU cores and the memory size in MB, respectively. errorLimit.record is the threshold for the number of error records. sqlTimeout and noFlowTimeout are the SQL timeout and no-flow timeout in minutes, respectively. timeZone is the runtime zone. Objects are recursively merged by key, arrays are replaced as a whole, and null is ignored. Serialize only the keys to be modified, because the complete model may bring in default values.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;speed&quot;:{&quot;concurrent&quot;:5}}</p>
             */
            public Builder settings(String settings) {
                this.settings = settings;
                return this;
            }

            /**
             * <p>Specifies whether to submit the task. If this parameter is omitted or set to false, configuration changes only save the draft, and pure directory changes only move the task. If this parameter is set to true, the system verifies and submits the draft first, and then performs the directory move in this request. For dual-environment projects, you must still publish the task separately.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder submit(Boolean submit) {
                this.submit = submit;
                return this;
            }

            public UpdateCommand build() {
                return new UpdateCommand(this);
            } 

        } 

    }
}
