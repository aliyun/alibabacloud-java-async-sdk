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
 * {@link GetIDEEventDetailResponseBody} extends {@link TeaModel}
 *
 * <p>GetIDEEventDetailResponseBody</p>
 */
public class GetIDEEventDetailResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("EventDetail")
    private EventDetail eventDetail;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetIDEEventDetailResponseBody(Builder builder) {
        this.eventDetail = builder.eventDetail;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetIDEEventDetailResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return eventDetail
     */
    public EventDetail getEventDetail() {
        return this.eventDetail;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private EventDetail eventDetail; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetIDEEventDetailResponseBody model) {
            this.eventDetail = model.eventDetail;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The data snapshot when the extension point event is triggered.</p>
         * <p>The valid fields in the data snapshot vary based on the message event type. For more information, refer to the field descriptions of each message event.</p>
         */
        public Builder eventDetail(EventDetail eventDetail) {
            this.eventDetail = eventDetail;
            return this;
        }

        /**
         * <p>The unique identifier of the request. This ID is used for troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>8abcb91f-d266-4073-b907-2ed670378ed1</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetIDEEventDetailResponseBody build() {
            return new GetIDEEventDetailResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetIDEEventDetailResponseBody} extends {@link TeaModel}
     *
     * <p>GetIDEEventDetailResponseBody</p>
     */
    public static class FilePropertyContent extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BusinessId")
        private Long businessId;

        @com.aliyun.core.annotation.NameInMap("CurrentVersion")
        private Long currentVersion;

        @com.aliyun.core.annotation.NameInMap("DataSourceName")
        private String dataSourceName;

        @com.aliyun.core.annotation.NameInMap("FolderId")
        private String folderId;

        @com.aliyun.core.annotation.NameInMap("Owner")
        private String owner;

        @com.aliyun.core.annotation.NameInMap("ParentFileId")
        private Long parentFileId;

        private FilePropertyContent(Builder builder) {
            this.businessId = builder.businessId;
            this.currentVersion = builder.currentVersion;
            this.dataSourceName = builder.dataSourceName;
            this.folderId = builder.folderId;
            this.owner = builder.owner;
            this.parentFileId = builder.parentFileId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FilePropertyContent create() {
            return builder().build();
        }

        /**
         * @return businessId
         */
        public Long getBusinessId() {
            return this.businessId;
        }

        /**
         * @return currentVersion
         */
        public Long getCurrentVersion() {
            return this.currentVersion;
        }

        /**
         * @return dataSourceName
         */
        public String getDataSourceName() {
            return this.dataSourceName;
        }

        /**
         * @return folderId
         */
        public String getFolderId() {
            return this.folderId;
        }

        /**
         * @return owner
         */
        public String getOwner() {
            return this.owner;
        }

        /**
         * @return parentFileId
         */
        public Long getParentFileId() {
            return this.parentFileId;
        }

        public static final class Builder {
            private Long businessId; 
            private Long currentVersion; 
            private String dataSourceName; 
            private String folderId; 
            private String owner; 
            private Long parentFileId; 

            private Builder() {
            } 

            private Builder(FilePropertyContent model) {
                this.businessId = model.businessId;
                this.currentVersion = model.currentVersion;
                this.dataSourceName = model.dataSourceName;
                this.folderId = model.folderId;
                this.owner = model.owner;
                this.parentFileId = model.parentFileId;
            } 

            /**
             * <p>The ID of the workflow to which the file belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>74328</p>
             */
            public Builder businessId(Long businessId) {
                this.businessId = businessId;
                return this;
            }

            /**
             * <p>The latest version of the current file.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder currentVersion(Long currentVersion) {
                this.currentVersion = currentVersion;
                return this;
            }

            /**
             * <p>The unique identifier of the data source associated with the file.</p>
             * 
             * <strong>example:</strong>
             * <p>odps_source</p>
             */
            public Builder dataSourceName(String dataSourceName) {
                this.dataSourceName = dataSourceName;
                return this;
            }

            /**
             * <p>The ID of the folder to which the file belongs. You can call the <a href="https://help.aliyun.com/document_detail/173952.html">GetFolder</a> operation to query the file details by folder ID.</p>
             * 
             * <strong>example:</strong>
             * <p>aldurie78l2falure</p>
             */
            public Builder folderId(String folderId) {
                this.folderId = folderId;
                return this;
            }

            /**
             * <p>The owner of the file.</p>
             * 
             * <strong>example:</strong>
             * <p>7384234****</p>
             */
            public Builder owner(String owner) {
                this.owner = owner;
                return this;
            }

            /**
             * <p>The node ID of the loop node or traversal node to which the file belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>1234122</p>
             */
            public Builder parentFileId(Long parentFileId) {
                this.parentFileId = parentFileId;
                return this;
            }

            public FilePropertyContent build() {
                return new FilePropertyContent(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetIDEEventDetailResponseBody} extends {@link TeaModel}
     *
     * <p>GetIDEEventDetailResponseBody</p>
     */
    public static class InputList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Input")
        private String input;

        @com.aliyun.core.annotation.NameInMap("ParseType")
        private String parseType;

        private InputList(Builder builder) {
            this.input = builder.input;
            this.parseType = builder.parseType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static InputList create() {
            return builder().build();
        }

        /**
         * @return input
         */
        public String getInput() {
            return this.input;
        }

        /**
         * @return parseType
         */
        public String getParseType() {
            return this.parseType;
        }

        public static final class Builder {
            private String input; 
            private String parseType; 

            private Builder() {
            } 

            private Builder(InputList model) {
                this.input = model.input;
                this.parseType = model.parseType;
            } 

            /**
             * <p>The output name of the upstream file on which the file depends.</p>
             * <p>This parameter corresponds to the &quot;Upstream node output name&quot; under &quot;Scheduling configuration &gt; Scheduling dependencies &gt; Dependent upstream nodes&quot; for data development tasks in the <a href="https://workbench.data.aliyun.com/console">DataWorks console</a>.</p>
             * 
             * <strong>example:</strong>
             * <p>dw_project_root</p>
             */
            public Builder input(String input) {
                this.input = input;
                return this;
            }

            /**
             * <p>The method used to configure file dependencies. Valid values:</p>
             * <ul>
             * <li>MANUAL: Manual configuration</li>
             * <li>AUTO: Automatic parsing</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>MANUAL</p>
             */
            public Builder parseType(String parseType) {
                this.parseType = parseType;
                return this;
            }

            public InputList build() {
                return new InputList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetIDEEventDetailResponseBody} extends {@link TeaModel}
     *
     * <p>GetIDEEventDetailResponseBody</p>
     */
    public static class OutputList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Output")
        private String output;

        @com.aliyun.core.annotation.NameInMap("RefTableName")
        private String refTableName;

        private OutputList(Builder builder) {
            this.output = builder.output;
            this.refTableName = builder.refTableName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OutputList create() {
            return builder().build();
        }

        /**
         * @return output
         */
        public String getOutput() {
            return this.output;
        }

        /**
         * @return refTableName
         */
        public String getRefTableName() {
            return this.refTableName;
        }

        public static final class Builder {
            private String output; 
            private String refTableName; 

            private Builder() {
            } 

            private Builder(OutputList model) {
                this.output = model.output;
                this.refTableName = model.refTableName;
            } 

            /**
             * <p>The output name of the file.</p>
             * <p>This parameter corresponds to the &quot;Output name&quot; under &quot;Scheduling configuration &gt; Scheduling dependencies &gt; Output name of the current node&quot; for data development tasks in the <a href="https://workbench.data.aliyun.com/console">DataWorks console</a>.</p>
             * 
             * <strong>example:</strong>
             * <p>dw_project.002_out</p>
             */
            public Builder output(String output) {
                this.output = output;
                return this;
            }

            /**
             * <p>The output table name of the file.</p>
             * <p>This parameter corresponds to the &quot;Output table name&quot; under &quot;Scheduling configuration &gt; Scheduling dependencies &gt; Output name of the current node&quot; for data development tasks in the <a href="https://workbench.data.aliyun.com/console">DataWorks console</a>.</p>
             * 
             * <strong>example:</strong>
             * <p>ods_user_info_d</p>
             */
            public Builder refTableName(String refTableName) {
                this.refTableName = refTableName;
                return this;
            }

            public OutputList build() {
                return new OutputList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetIDEEventDetailResponseBody} extends {@link TeaModel}
     *
     * <p>GetIDEEventDetailResponseBody</p>
     */
    public static class NodeConfiguration extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AutoRerunIntervalMillis")
        private Long autoRerunIntervalMillis;

        @com.aliyun.core.annotation.NameInMap("AutoRerunTimes")
        private Long autoRerunTimes;

        @com.aliyun.core.annotation.NameInMap("CronExpress")
        private String cronExpress;

        @com.aliyun.core.annotation.NameInMap("CycleType")
        private String cycleType;

        @com.aliyun.core.annotation.NameInMap("DependentNodeIdList")
        private String dependentNodeIdList;

        @com.aliyun.core.annotation.NameInMap("DependentType")
        private String dependentType;

        @com.aliyun.core.annotation.NameInMap("InputList")
        private java.util.List<InputList> inputList;

        @com.aliyun.core.annotation.NameInMap("OutputList")
        private java.util.List<OutputList> outputList;

        @com.aliyun.core.annotation.NameInMap("ParaValue")
        private String paraValue;

        @com.aliyun.core.annotation.NameInMap("RerunMode")
        private String rerunMode;

        @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
        private Long resourceGroupId;

        @com.aliyun.core.annotation.NameInMap("SchedulerType")
        private String schedulerType;

        private NodeConfiguration(Builder builder) {
            this.autoRerunIntervalMillis = builder.autoRerunIntervalMillis;
            this.autoRerunTimes = builder.autoRerunTimes;
            this.cronExpress = builder.cronExpress;
            this.cycleType = builder.cycleType;
            this.dependentNodeIdList = builder.dependentNodeIdList;
            this.dependentType = builder.dependentType;
            this.inputList = builder.inputList;
            this.outputList = builder.outputList;
            this.paraValue = builder.paraValue;
            this.rerunMode = builder.rerunMode;
            this.resourceGroupId = builder.resourceGroupId;
            this.schedulerType = builder.schedulerType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NodeConfiguration create() {
            return builder().build();
        }

        /**
         * @return autoRerunIntervalMillis
         */
        public Long getAutoRerunIntervalMillis() {
            return this.autoRerunIntervalMillis;
        }

        /**
         * @return autoRerunTimes
         */
        public Long getAutoRerunTimes() {
            return this.autoRerunTimes;
        }

        /**
         * @return cronExpress
         */
        public String getCronExpress() {
            return this.cronExpress;
        }

        /**
         * @return cycleType
         */
        public String getCycleType() {
            return this.cycleType;
        }

        /**
         * @return dependentNodeIdList
         */
        public String getDependentNodeIdList() {
            return this.dependentNodeIdList;
        }

        /**
         * @return dependentType
         */
        public String getDependentType() {
            return this.dependentType;
        }

        /**
         * @return inputList
         */
        public java.util.List<InputList> getInputList() {
            return this.inputList;
        }

        /**
         * @return outputList
         */
        public java.util.List<OutputList> getOutputList() {
            return this.outputList;
        }

        /**
         * @return paraValue
         */
        public String getParaValue() {
            return this.paraValue;
        }

        /**
         * @return rerunMode
         */
        public String getRerunMode() {
            return this.rerunMode;
        }

        /**
         * @return resourceGroupId
         */
        public Long getResourceGroupId() {
            return this.resourceGroupId;
        }

        /**
         * @return schedulerType
         */
        public String getSchedulerType() {
            return this.schedulerType;
        }

        public static final class Builder {
            private Long autoRerunIntervalMillis; 
            private Long autoRerunTimes; 
            private String cronExpress; 
            private String cycleType; 
            private String dependentNodeIdList; 
            private String dependentType; 
            private java.util.List<InputList> inputList; 
            private java.util.List<OutputList> outputList; 
            private String paraValue; 
            private String rerunMode; 
            private Long resourceGroupId; 
            private String schedulerType; 

            private Builder() {
            } 

            private Builder(NodeConfiguration model) {
                this.autoRerunIntervalMillis = model.autoRerunIntervalMillis;
                this.autoRerunTimes = model.autoRerunTimes;
                this.cronExpress = model.cronExpress;
                this.cycleType = model.cycleType;
                this.dependentNodeIdList = model.dependentNodeIdList;
                this.dependentType = model.dependentType;
                this.inputList = model.inputList;
                this.outputList = model.outputList;
                this.paraValue = model.paraValue;
                this.rerunMode = model.rerunMode;
                this.resourceGroupId = model.resourceGroupId;
                this.schedulerType = model.schedulerType;
            } 

            /**
             * <p>The interval for automatic reruns, in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>120000</p>
             */
            public Builder autoRerunIntervalMillis(Long autoRerunIntervalMillis) {
                this.autoRerunIntervalMillis = autoRerunIntervalMillis;
                return this;
            }

            /**
             * <p>The number of automatic reruns.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder autoRerunTimes(Long autoRerunTimes) {
                this.autoRerunTimes = autoRerunTimes;
                return this;
            }

            /**
             * <p>The cron expression for scheduling.</p>
             * 
             * <strong>example:</strong>
             * <p>00 05 00 * * ?</p>
             */
            public Builder cronExpress(String cronExpress) {
                this.cronExpress = cronExpress;
                return this;
            }

            /**
             * <p>The type of the scheduling cycle. Valid values: NOT_DAY (minute and hour) and DAY (day, week, and month).</p>
             * <p>This parameter corresponds to the &quot;Scheduling configuration &gt; Time attributes &gt; Scheduling cycle&quot; setting for data development tasks in the <a href="https://workbench.data.aliyun.com/console">DataWorks console</a>.</p>
             * 
             * <strong>example:</strong>
             * <p>DAY</p>
             */
            public Builder cycleType(String cycleType) {
                this.cycleType = cycleType;
                return this;
            }

            /**
             * <p>The IDs of the nodes on which the current file depends. This parameter is used for the Settings of the specific node IDs on which the current file depends when the DependentType parameter settings are set to USER_DEFINE. Separate multiple node IDs with commas (,).</p>
             * <p>This parameter corresponds to the Settings in &quot;Scheduling Settings &gt; Scheduling dependencies &gt; Cross-epoch dependencies (formerly Previous epoch)&quot; for data development tasks in the <a href="https://workbench.data.aliyun.com/console">DataWorks console</a> when &quot;Other nodes&quot; is selected for the dependent item.</p>
             * 
             * <strong>example:</strong>
             * <p>5,10,15,20</p>
             */
            public Builder dependentNodeIdList(String dependentNodeIdList) {
                this.dependentNodeIdList = dependentNodeIdList;
                return this;
            }

            /**
             * <p>The method used to depend on the previous cycle. Valid values:</p>
             * <ul>
             * <li>SELF: The dependent item is the current node.</li>
             * <li>CHILD: The dependent item is the first-level child node.</li>
             * <li>USER_DEFINE: The dependent item is another node.</li>
             * <li>NONE: No dependent item is selected, which means the node does not depend on the previous cycle.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>USER_DEFINE</p>
             */
            public Builder dependentType(String dependentType) {
                this.dependentType = dependentType;
                return this;
            }

            /**
             * <p>The output information of the upstream files on which the file depends.</p>
             */
            public Builder inputList(java.util.List<InputList> inputList) {
                this.inputList = inputList;
                return this;
            }

            /**
             * <p>The output information of the file.</p>
             */
            public Builder outputList(java.util.List<OutputList> outputList) {
                this.outputList = outputList;
                return this;
            }

            /**
             * <p>The scheduling parameters.</p>
             * <p>This parameter corresponds to the &quot;Scheduling configuration &gt; Parameters&quot; setting for data development tasks in the <a href="https://workbench.data.aliyun.com/console">DataWorks console</a>. For more information, see <a href="https://help.aliyun.com/document_detail/137548.html">Scheduling parameters</a>.</p>
             * 
             * <strong>example:</strong>
             * <p>a=x b=y</p>
             */
            public Builder paraValue(String paraValue) {
                this.paraValue = paraValue;
                return this;
            }

            /**
             * <p>The rerun mode. Valid values:</p>
             * <ul>
             * <li>ALL_ALLOWED: The node can be rerun after a successful or failed run.</li>
             * <li>FAILURE_ALLOWED: The node cannot be rerun after a successful run, but can be rerun after a failed run.</li>
             * <li>ALL_DENIED: The node cannot be rerun regardless of whether the previous run was successful or failed.</li>
             * </ul>
             * <p>This parameter corresponds to the &quot;Scheduling configuration &gt; Time attributes &gt; Rerun mode&quot; setting for data development tasks in the <a href="https://workbench.data.aliyun.com/console">DataWorks console</a>.</p>
             * 
             * <strong>example:</strong>
             * <p>ALL_ALLOWED</p>
             */
            public Builder rerunMode(String rerunMode) {
                this.rerunMode = rerunMode;
                return this;
            }

            /**
             * <p>The resource group used when the task is executed after the file is deployed as a task. You can call the <a href="https://help.aliyun.com/document_detail/173913.html">ListResourceGroups</a> operation to obtain the list of available resource groups in the workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>375827434852437</p>
             */
            public Builder resourceGroupId(Long resourceGroupId) {
                this.resourceGroupId = resourceGroupId;
                return this;
            }

            /**
             * <p>The scheduling type. Valid values:</p>
             * <ul>
             * <li>NORMAL: Normal scheduled task</li>
             * <li>MANUAL: Manual task, which is not scheduled on a daily basis and corresponds to a node under a manual workflow</li>
             * <li>PAUSE: Paused task</li>
             * <li>SKIP: Dry run task, which is scheduled on a daily basis but is directly set to successful when the scheduling is started</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>NORMAL</p>
             */
            public Builder schedulerType(String schedulerType) {
                this.schedulerType = schedulerType;
                return this;
            }

            public NodeConfiguration build() {
                return new NodeConfiguration(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetIDEEventDetailResponseBody} extends {@link TeaModel}
     *
     * <p>GetIDEEventDetailResponseBody</p>
     */
    public static class CommittedFile extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ChangeType")
        private String changeType;

        @com.aliyun.core.annotation.NameInMap("Comment")
        private String comment;

        @com.aliyun.core.annotation.NameInMap("Committor")
        private String committor;

        @com.aliyun.core.annotation.NameInMap("Content")
        private String content;

        @com.aliyun.core.annotation.NameInMap("FileId")
        private Long fileId;

        @com.aliyun.core.annotation.NameInMap("FileName")
        private String fileName;

        @com.aliyun.core.annotation.NameInMap("FilePropertyContent")
        private FilePropertyContent filePropertyContent;

        @com.aliyun.core.annotation.NameInMap("FileType")
        private Long fileType;

        @com.aliyun.core.annotation.NameInMap("NodeConfiguration")
        private NodeConfiguration nodeConfiguration;

        @com.aliyun.core.annotation.NameInMap("NodeId")
        private Long nodeId;

        @com.aliyun.core.annotation.NameInMap("UseType")
        private String useType;

        private CommittedFile(Builder builder) {
            this.changeType = builder.changeType;
            this.comment = builder.comment;
            this.committor = builder.committor;
            this.content = builder.content;
            this.fileId = builder.fileId;
            this.fileName = builder.fileName;
            this.filePropertyContent = builder.filePropertyContent;
            this.fileType = builder.fileType;
            this.nodeConfiguration = builder.nodeConfiguration;
            this.nodeId = builder.nodeId;
            this.useType = builder.useType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CommittedFile create() {
            return builder().build();
        }

        /**
         * @return changeType
         */
        public String getChangeType() {
            return this.changeType;
        }

        /**
         * @return comment
         */
        public String getComment() {
            return this.comment;
        }

        /**
         * @return committor
         */
        public String getCommittor() {
            return this.committor;
        }

        /**
         * @return content
         */
        public String getContent() {
            return this.content;
        }

        /**
         * @return fileId
         */
        public Long getFileId() {
            return this.fileId;
        }

        /**
         * @return fileName
         */
        public String getFileName() {
            return this.fileName;
        }

        /**
         * @return filePropertyContent
         */
        public FilePropertyContent getFilePropertyContent() {
            return this.filePropertyContent;
        }

        /**
         * @return fileType
         */
        public Long getFileType() {
            return this.fileType;
        }

        /**
         * @return nodeConfiguration
         */
        public NodeConfiguration getNodeConfiguration() {
            return this.nodeConfiguration;
        }

        /**
         * @return nodeId
         */
        public Long getNodeId() {
            return this.nodeId;
        }

        /**
         * @return useType
         */
        public String getUseType() {
            return this.useType;
        }

        public static final class Builder {
            private String changeType; 
            private String comment; 
            private String committor; 
            private String content; 
            private Long fileId; 
            private String fileName; 
            private FilePropertyContent filePropertyContent; 
            private Long fileType; 
            private NodeConfiguration nodeConfiguration; 
            private Long nodeId; 
            private String useType; 

            private Builder() {
            } 

            private Builder(CommittedFile model) {
                this.changeType = model.changeType;
                this.comment = model.comment;
                this.committor = model.committor;
                this.content = model.content;
                this.fileId = model.fileId;
                this.fileName = model.fileName;
                this.filePropertyContent = model.filePropertyContent;
                this.fileType = model.fileType;
                this.nodeConfiguration = model.nodeConfiguration;
                this.nodeId = model.nodeId;
                this.useType = model.useType;
            } 

            /**
             * <p>The change type of the current file version. Valid values: CREATE, UPDATE, and DELETE.</p>
             * 
             * <strong>example:</strong>
             * <p>UPDATE</p>
             */
            public Builder changeType(String changeType) {
                this.changeType = changeType;
                return this;
            }

            /**
             * <p>The description of the current file version.</p>
             * 
             * <strong>example:</strong>
             * <p>Second version submission</p>
             */
            public Builder comment(String comment) {
                this.comment = comment;
                return this;
            }

            /**
             * <p>The ID of the Alibaba Cloud user who generated the current file version.</p>
             * 
             * <strong>example:</strong>
             * <p>7384234****</p>
             */
            public Builder committor(String committor) {
                this.committor = committor;
                return this;
            }

            /**
             * <p>The file code that generates the current file version.</p>
             * 
             * <strong>example:</strong>
             * <p>SHOW TABLES;</p>
             */
            public Builder content(String content) {
                this.content = content;
                return this;
            }

            /**
             * <p>The ID of the file.</p>
             * 
             * <strong>example:</strong>
             * <p>1234123</p>
             */
            public Builder fileId(Long fileId) {
                this.fileId = fileId;
                return this;
            }

            /**
             * <p>The name of the file.</p>
             * 
             * <strong>example:</strong>
             * <p>hello_dataworks.sql</p>
             */
            public Builder fileName(String fileName) {
                this.fileName = fileName;
                return this;
            }

            /**
             * <p>The additional properties of the file.</p>
             */
            public Builder filePropertyContent(FilePropertyContent filePropertyContent) {
                this.filePropertyContent = filePropertyContent;
                return this;
            }

            /**
             * <p>The file type. The code varies based on the file type. For more information, see <a href="https://help.aliyun.com/document_detail/600169.html">DataWorks node collection</a>.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder fileType(Long fileType) {
                this.fileType = fileType;
                return this;
            }

            /**
             * <p>The scheduling property configurations of the file.</p>
             */
            public Builder nodeConfiguration(NodeConfiguration nodeConfiguration) {
                this.nodeConfiguration = nodeConfiguration;
                return this;
            }

            /**
             * <p>The ID of the scheduling node.</p>
             * 
             * <strong>example:</strong>
             * <p>421429</p>
             */
            public Builder nodeId(Long nodeId) {
                this.nodeId = nodeId;
                return this;
            }

            /**
             * <p>The functional module to which the file belongs. Valid values:</p>
             * <ul>
             * <li>NORMAL: Data development</li>
             * <li>MANUAL: Manual task</li>
             * <li>MANUAL_BIZ: Manual workflow</li>
             * <li>SKIP: Dry run scheduling in data development</li>
             * <li>ADHOCQUERY: Ad hoc query</li>
             * <li>COMPONENT: Component management</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>NORMAL</p>
             */
            public Builder useType(String useType) {
                this.useType = useType;
                return this;
            }

            public CommittedFile build() {
                return new CommittedFile(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetIDEEventDetailResponseBody} extends {@link TeaModel}
     *
     * <p>GetIDEEventDetailResponseBody</p>
     */
    public static class DeletedFile extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BusinessId")
        private Long businessId;

        @com.aliyun.core.annotation.NameInMap("Content")
        private String content;

        @com.aliyun.core.annotation.NameInMap("CurrentVersion")
        private Long currentVersion;

        @com.aliyun.core.annotation.NameInMap("DataSourceName")
        private String dataSourceName;

        @com.aliyun.core.annotation.NameInMap("FileId")
        private Long fileId;

        @com.aliyun.core.annotation.NameInMap("FileName")
        private String fileName;

        @com.aliyun.core.annotation.NameInMap("FileType")
        private Long fileType;

        @com.aliyun.core.annotation.NameInMap("FolderId")
        private String folderId;

        @com.aliyun.core.annotation.NameInMap("NodeId")
        private Long nodeId;

        @com.aliyun.core.annotation.NameInMap("Owner")
        private String owner;

        @com.aliyun.core.annotation.NameInMap("ParentFileId")
        private Long parentFileId;

        @com.aliyun.core.annotation.NameInMap("UseType")
        private String useType;

        private DeletedFile(Builder builder) {
            this.businessId = builder.businessId;
            this.content = builder.content;
            this.currentVersion = builder.currentVersion;
            this.dataSourceName = builder.dataSourceName;
            this.fileId = builder.fileId;
            this.fileName = builder.fileName;
            this.fileType = builder.fileType;
            this.folderId = builder.folderId;
            this.nodeId = builder.nodeId;
            this.owner = builder.owner;
            this.parentFileId = builder.parentFileId;
            this.useType = builder.useType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DeletedFile create() {
            return builder().build();
        }

        /**
         * @return businessId
         */
        public Long getBusinessId() {
            return this.businessId;
        }

        /**
         * @return content
         */
        public String getContent() {
            return this.content;
        }

        /**
         * @return currentVersion
         */
        public Long getCurrentVersion() {
            return this.currentVersion;
        }

        /**
         * @return dataSourceName
         */
        public String getDataSourceName() {
            return this.dataSourceName;
        }

        /**
         * @return fileId
         */
        public Long getFileId() {
            return this.fileId;
        }

        /**
         * @return fileName
         */
        public String getFileName() {
            return this.fileName;
        }

        /**
         * @return fileType
         */
        public Long getFileType() {
            return this.fileType;
        }

        /**
         * @return folderId
         */
        public String getFolderId() {
            return this.folderId;
        }

        /**
         * @return nodeId
         */
        public Long getNodeId() {
            return this.nodeId;
        }

        /**
         * @return owner
         */
        public String getOwner() {
            return this.owner;
        }

        /**
         * @return parentFileId
         */
        public Long getParentFileId() {
            return this.parentFileId;
        }

        /**
         * @return useType
         */
        public String getUseType() {
            return this.useType;
        }

        public static final class Builder {
            private Long businessId; 
            private String content; 
            private Long currentVersion; 
            private String dataSourceName; 
            private Long fileId; 
            private String fileName; 
            private Long fileType; 
            private String folderId; 
            private Long nodeId; 
            private String owner; 
            private Long parentFileId; 
            private String useType; 

            private Builder() {
            } 

            private Builder(DeletedFile model) {
                this.businessId = model.businessId;
                this.content = model.content;
                this.currentVersion = model.currentVersion;
                this.dataSourceName = model.dataSourceName;
                this.fileId = model.fileId;
                this.fileName = model.fileName;
                this.fileType = model.fileType;
                this.folderId = model.folderId;
                this.nodeId = model.nodeId;
                this.owner = model.owner;
                this.parentFileId = model.parentFileId;
                this.useType = model.useType;
            } 

            /**
             * <p>The ID of the workflow to which the file belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>74328</p>
             */
            public Builder businessId(Long businessId) {
                this.businessId = businessId;
                return this;
            }

            /**
             * <p>The file code that generates the current file version.</p>
             * 
             * <strong>example:</strong>
             * <p>SHOW TABLES;</p>
             */
            public Builder content(String content) {
                this.content = content;
                return this;
            }

            /**
             * <p>The latest version of the current file.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder currentVersion(Long currentVersion) {
                this.currentVersion = currentVersion;
                return this;
            }

            /**
             * <p>The unique identifier of the data source associated with the file.</p>
             * 
             * <strong>example:</strong>
             * <p>odps_source</p>
             */
            public Builder dataSourceName(String dataSourceName) {
                this.dataSourceName = dataSourceName;
                return this;
            }

            /**
             * <p>The ID of the file.</p>
             * 
             * <strong>example:</strong>
             * <p>1234123</p>
             */
            public Builder fileId(Long fileId) {
                this.fileId = fileId;
                return this;
            }

            /**
             * <p>The name of the file.</p>
             * 
             * <strong>example:</strong>
             * <p>hello_dataworks.sql</p>
             */
            public Builder fileName(String fileName) {
                this.fileName = fileName;
                return this;
            }

            /**
             * <p>The file type. The code varies based on the file type. For more information, see <a href="https://help.aliyun.com/document_detail/600169.html">DataWorks node collection</a>.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder fileType(Long fileType) {
                this.fileType = fileType;
                return this;
            }

            /**
             * <p>The ID of the folder to which the file belongs. You can call the <a href="https://help.aliyun.com/document_detail/173952.html">GetFolder</a> operation to query the file details by folder ID.</p>
             * 
             * <strong>example:</strong>
             * <p>aldurie78l2falure</p>
             */
            public Builder folderId(String folderId) {
                this.folderId = folderId;
                return this;
            }

            /**
             * <p>The ID of the scheduling node.</p>
             * 
             * <strong>example:</strong>
             * <p>421429</p>
             */
            public Builder nodeId(Long nodeId) {
                this.nodeId = nodeId;
                return this;
            }

            /**
             * <p>The owner of the file.</p>
             * 
             * <strong>example:</strong>
             * <p>7384234****</p>
             */
            public Builder owner(String owner) {
                this.owner = owner;
                return this;
            }

            /**
             * <p>The node ID of the loop node or traversal node to which the file belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>1234122</p>
             */
            public Builder parentFileId(Long parentFileId) {
                this.parentFileId = parentFileId;
                return this;
            }

            /**
             * <p>The functional module to which the file belongs. Valid values:</p>
             * <ul>
             * <li>NORMAL: Data development</li>
             * <li>MANUAL: Manual task</li>
             * <li>MANUAL_BIZ: Manual workflow</li>
             * <li>SKIP: Dry run scheduling in data development</li>
             * <li>ADHOCQUERY: Ad hoc query</li>
             * <li>COMPONENT: Component management</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>NORMAL</p>
             */
            public Builder useType(String useType) {
                this.useType = useType;
                return this;
            }

            public DeletedFile build() {
                return new DeletedFile(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetIDEEventDetailResponseBody} extends {@link TeaModel}
     *
     * <p>GetIDEEventDetailResponseBody</p>
     */
    public static class FileExecutionCommand extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Content")
        private String content;

        @com.aliyun.core.annotation.NameInMap("DataSourceName")
        private String dataSourceName;

        @com.aliyun.core.annotation.NameInMap("FileId")
        private Long fileId;

        @com.aliyun.core.annotation.NameInMap("FileType")
        private Long fileType;

        private FileExecutionCommand(Builder builder) {
            this.content = builder.content;
            this.dataSourceName = builder.dataSourceName;
            this.fileId = builder.fileId;
            this.fileType = builder.fileType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FileExecutionCommand create() {
            return builder().build();
        }

        /**
         * @return content
         */
        public String getContent() {
            return this.content;
        }

        /**
         * @return dataSourceName
         */
        public String getDataSourceName() {
            return this.dataSourceName;
        }

        /**
         * @return fileId
         */
        public Long getFileId() {
            return this.fileId;
        }

        /**
         * @return fileType
         */
        public Long getFileType() {
            return this.fileType;
        }

        public static final class Builder {
            private String content; 
            private String dataSourceName; 
            private Long fileId; 
            private Long fileType; 

            private Builder() {
            } 

            private Builder(FileExecutionCommand model) {
                this.content = model.content;
                this.dataSourceName = model.dataSourceName;
                this.fileId = model.fileId;
                this.fileType = model.fileType;
            } 

            /**
             * <p>The file code that generates the current file version.</p>
             * 
             * <strong>example:</strong>
             * <p>SHOW TABLES;</p>
             */
            public Builder content(String content) {
                this.content = content;
                return this;
            }

            /**
             * <p>The unique identifier of the data source associated with the file.</p>
             * 
             * <strong>example:</strong>
             * <p>odps_source</p>
             */
            public Builder dataSourceName(String dataSourceName) {
                this.dataSourceName = dataSourceName;
                return this;
            }

            /**
             * <p>The ID of the file.</p>
             * 
             * <strong>example:</strong>
             * <p>1234123</p>
             */
            public Builder fileId(Long fileId) {
                this.fileId = fileId;
                return this;
            }

            /**
             * <p>The file type. The code varies based on the file type. For more information, see <a href="https://help.aliyun.com/document_detail/600169.html">DataWorks node collection</a>.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder fileType(Long fileType) {
                this.fileType = fileType;
                return this;
            }

            public FileExecutionCommand build() {
                return new FileExecutionCommand(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetIDEEventDetailResponseBody} extends {@link TeaModel}
     *
     * <p>GetIDEEventDetailResponseBody</p>
     */
    public static class Columns extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ColumnName")
        private String columnName;

        @com.aliyun.core.annotation.NameInMap("ColumnType")
        private String columnType;

        @com.aliyun.core.annotation.NameInMap("Comment")
        private String comment;

        @com.aliyun.core.annotation.NameInMap("IsPartitionColumn")
        private Boolean isPartitionColumn;

        private Columns(Builder builder) {
            this.columnName = builder.columnName;
            this.columnType = builder.columnType;
            this.comment = builder.comment;
            this.isPartitionColumn = builder.isPartitionColumn;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Columns create() {
            return builder().build();
        }

        /**
         * @return columnName
         */
        public String getColumnName() {
            return this.columnName;
        }

        /**
         * @return columnType
         */
        public String getColumnType() {
            return this.columnType;
        }

        /**
         * @return comment
         */
        public String getComment() {
            return this.comment;
        }

        /**
         * @return isPartitionColumn
         */
        public Boolean getIsPartitionColumn() {
            return this.isPartitionColumn;
        }

        public static final class Builder {
            private String columnName; 
            private String columnType; 
            private String comment; 
            private Boolean isPartitionColumn; 

            private Builder() {
            } 

            private Builder(Columns model) {
                this.columnName = model.columnName;
                this.columnType = model.columnType;
                this.comment = model.comment;
                this.isPartitionColumn = model.isPartitionColumn;
            } 

            /**
             * <p>The name of the field.</p>
             * 
             * <strong>example:</strong>
             * <p>ID</p>
             */
            public Builder columnName(String columnName) {
                this.columnName = columnName;
                return this;
            }

            /**
             * <p>The type of the field.</p>
             * 
             * <strong>example:</strong>
             * <p>BIGINT</p>
             */
            public Builder columnType(String columnType) {
                this.columnType = columnType;
                return this;
            }

            /**
             * <p>The comment of the field.</p>
             * 
             * <strong>example:</strong>
             * <p>ID</p>
             */
            public Builder comment(String comment) {
                this.comment = comment;
                return this;
            }

            /**
             * <p>Specifies whether the field is a partition field. Valid values:</p>
             * <ul>
             * <li>true: The field is a partition field.</li>
             * <li>false: The field is not a partition field.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder isPartitionColumn(Boolean isPartitionColumn) {
                this.isPartitionColumn = isPartitionColumn;
                return this;
            }

            public Columns build() {
                return new Columns(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetIDEEventDetailResponseBody} extends {@link TeaModel}
     *
     * <p>GetIDEEventDetailResponseBody</p>
     */
    public static class TableModel extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Columns")
        private java.util.List<Columns> columns;

        @com.aliyun.core.annotation.NameInMap("Comment")
        private String comment;

        @com.aliyun.core.annotation.NameInMap("DataSourceName")
        private String dataSourceName;

        @com.aliyun.core.annotation.NameInMap("Env")
        private String env;

        @com.aliyun.core.annotation.NameInMap("LifeCycle")
        private Long lifeCycle;

        @com.aliyun.core.annotation.NameInMap("Location")
        private String location;

        @com.aliyun.core.annotation.NameInMap("TableName")
        private String tableName;

        private TableModel(Builder builder) {
            this.columns = builder.columns;
            this.comment = builder.comment;
            this.dataSourceName = builder.dataSourceName;
            this.env = builder.env;
            this.lifeCycle = builder.lifeCycle;
            this.location = builder.location;
            this.tableName = builder.tableName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TableModel create() {
            return builder().build();
        }

        /**
         * @return columns
         */
        public java.util.List<Columns> getColumns() {
            return this.columns;
        }

        /**
         * @return comment
         */
        public String getComment() {
            return this.comment;
        }

        /**
         * @return dataSourceName
         */
        public String getDataSourceName() {
            return this.dataSourceName;
        }

        /**
         * @return env
         */
        public String getEnv() {
            return this.env;
        }

        /**
         * @return lifeCycle
         */
        public Long getLifeCycle() {
            return this.lifeCycle;
        }

        /**
         * @return location
         */
        public String getLocation() {
            return this.location;
        }

        /**
         * @return tableName
         */
        public String getTableName() {
            return this.tableName;
        }

        public static final class Builder {
            private java.util.List<Columns> columns; 
            private String comment; 
            private String dataSourceName; 
            private String env; 
            private Long lifeCycle; 
            private String location; 
            private String tableName; 

            private Builder() {
            } 

            private Builder(TableModel model) {
                this.columns = model.columns;
                this.comment = model.comment;
                this.dataSourceName = model.dataSourceName;
                this.env = model.env;
                this.lifeCycle = model.lifeCycle;
                this.location = model.location;
                this.tableName = model.tableName;
            } 

            /**
             * <p>The field information.</p>
             */
            public Builder columns(java.util.List<Columns> columns) {
                this.columns = columns;
                return this;
            }

            /**
             * <p>The comment of the table.</p>
             * 
             * <strong>example:</strong>
             * <p>A new table</p>
             */
            public Builder comment(String comment) {
                this.comment = comment;
                return this;
            }

            /**
             * <p>The unique identifier of the data source to which the table belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>odps_source</p>
             */
            public Builder dataSourceName(String dataSourceName) {
                this.dataSourceName = dataSourceName;
                return this;
            }

            /**
             * <p>The environment to which the table belongs. Valid values:</p>
             * <ul>
             * <li>DEV: Development environment</li>
             * <li>PROD: Production environment</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>DEV</p>
             */
            public Builder env(String env) {
                this.env = env;
                return this;
            }

            /**
             * <p>The lifecycle of the table. Unit: days.</p>
             * 
             * <strong>example:</strong>
             * <p>7</p>
             */
            public Builder lifeCycle(Long lifeCycle) {
                this.lifeCycle = lifeCycle;
                return this;
            }

            /**
             * <p>The location information of the external table.</p>
             * 
             * <strong>example:</strong>
             * <p>hdfs://path/to/object</p>
             */
            public Builder location(String location) {
                this.location = location;
                return this;
            }

            /**
             * <p>The name of the table.</p>
             * 
             * <strong>example:</strong>
             * <p>tb_hello</p>
             */
            public Builder tableName(String tableName) {
                this.tableName = tableName;
                return this;
            }

            public TableModel build() {
                return new TableModel(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetIDEEventDetailResponseBody} extends {@link TeaModel}
     *
     * <p>GetIDEEventDetailResponseBody</p>
     */
    public static class EventDetail extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CommittedFile")
        private CommittedFile committedFile;

        @com.aliyun.core.annotation.NameInMap("DeletedFile")
        private DeletedFile deletedFile;

        @com.aliyun.core.annotation.NameInMap("FileExecutionCommand")
        private FileExecutionCommand fileExecutionCommand;

        @com.aliyun.core.annotation.NameInMap("TableModel")
        private TableModel tableModel;

        private EventDetail(Builder builder) {
            this.committedFile = builder.committedFile;
            this.deletedFile = builder.deletedFile;
            this.fileExecutionCommand = builder.fileExecutionCommand;
            this.tableModel = builder.tableModel;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static EventDetail create() {
            return builder().build();
        }

        /**
         * @return committedFile
         */
        public CommittedFile getCommittedFile() {
            return this.committedFile;
        }

        /**
         * @return deletedFile
         */
        public DeletedFile getDeletedFile() {
            return this.deletedFile;
        }

        /**
         * @return fileExecutionCommand
         */
        public FileExecutionCommand getFileExecutionCommand() {
            return this.fileExecutionCommand;
        }

        /**
         * @return tableModel
         */
        public TableModel getTableModel() {
            return this.tableModel;
        }

        public static final class Builder {
            private CommittedFile committedFile; 
            private DeletedFile deletedFile; 
            private FileExecutionCommand fileExecutionCommand; 
            private TableModel tableModel; 

            private Builder() {
            } 

            private Builder(EventDetail model) {
                this.committedFile = model.committedFile;
                this.deletedFile = model.deletedFile;
                this.fileExecutionCommand = model.fileExecutionCommand;
                this.tableModel = model.tableModel;
            } 

            /**
             * <p>The snapshot when a file is committed and deployed.</p>
             * <p>This field is valid only when the Message type is IDE_FILE_SUBMIT_BEFORE or IDE_FILE_DEPLOY_BEFORE.</p>
             */
            public Builder committedFile(CommittedFile committedFile) {
                this.committedFile = committedFile;
                return this;
            }

            /**
             * <p>The snapshot information when a file is deleted. This field is valid when the Message type is IDE_FILE_DELETE_BEFORE.</p>
             */
            public Builder deletedFile(DeletedFile deletedFile) {
                this.deletedFile = deletedFile;
                return this;
            }

            /**
             * <p>The snapshot when the file code is executed. This field is valid when the Message type is IDE_FILE_EXECUTE_BEFORE.</p>
             */
            public Builder fileExecutionCommand(FileExecutionCommand fileExecutionCommand) {
                this.fileExecutionCommand = fileExecutionCommand;
                return this;
            }

            /**
             * <p>The snapshot when a table is committed and deployed. This field is valid when the Message type is IDE_TABLE_SUBMIT_BEFORE or IDE_TABLE_DEPLOY_BEFORE.</p>
             */
            public Builder tableModel(TableModel tableModel) {
                this.tableModel = tableModel;
                return this;
            }

            public EventDetail build() {
                return new EventDetail(this);
            } 

        } 

    }
}
