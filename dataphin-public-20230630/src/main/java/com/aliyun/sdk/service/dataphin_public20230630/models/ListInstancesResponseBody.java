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
 * {@link ListInstancesResponseBody} extends {@link TeaModel}
 *
 * <p>ListInstancesResponseBody</p>
 */
public class ListInstancesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("HttpStatusCode")
    private Integer httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("PageResult")
    private PageResult pageResult;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private ListInstancesResponseBody(Builder builder) {
        this.code = builder.code;
        this.httpStatusCode = builder.httpStatusCode;
        this.message = builder.message;
        this.pageResult = builder.pageResult;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListInstancesResponseBody create() {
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
     * @return pageResult
     */
    public PageResult getPageResult() {
        return this.pageResult;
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
        private Integer httpStatusCode; 
        private String message; 
        private PageResult pageResult; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(ListInstancesResponseBody model) {
            this.code = model.code;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.pageResult = model.pageResult;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The error code. A value of OK indicates that the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The HTTP status code returned by the backend.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The pagination result.</p>
         */
        public Builder pageResult(PageResult pageResult) {
            this.pageResult = pageResult;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>75DD06F8-1661-5A6E-B0A6-7E23133BDC60</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public ListInstancesResponseBody build() {
            return new ListInstancesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListInstancesResponseBody} extends {@link TeaModel}
     *
     * <p>ListInstancesResponseBody</p>
     */
    public static class BriefResourceGroupDto extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        private BriefResourceGroupDto(Builder builder) {
            this.id = builder.id;
            this.name = builder.name;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static BriefResourceGroupDto create() {
            return builder().build();
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String id; 
            private String name; 
            private String status; 

            private Builder() {
            } 

            private Builder(BriefResourceGroupDto model) {
                this.id = model.id;
                this.name = model.name;
                this.status = model.status;
            } 

            /**
             * <p>The resource group ID.</p>
             * 
             * <strong>example:</strong>
             * <p>rg-123456</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The resource group name.</p>
             * 
             * <strong>example:</strong>
             * <p>Default resource group</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The resource group status.</p>
             * 
             * <strong>example:</strong>
             * <p>NORMAL</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public BriefResourceGroupDto build() {
                return new BriefResourceGroupDto(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListInstancesResponseBody} extends {@link TeaModel}
     *
     * <p>ListInstancesResponseBody</p>
     */
    public static class ConfigBriefResourceGroupDto extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        private ConfigBriefResourceGroupDto(Builder builder) {
            this.id = builder.id;
            this.name = builder.name;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ConfigBriefResourceGroupDto create() {
            return builder().build();
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String id; 
            private String name; 
            private String status; 

            private Builder() {
            } 

            private Builder(ConfigBriefResourceGroupDto model) {
                this.id = model.id;
                this.name = model.name;
                this.status = model.status;
            } 

            /**
             * <p>The resource group ID.</p>
             * 
             * <strong>example:</strong>
             * <p>rg-123456</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The resource group name.</p>
             * 
             * <strong>example:</strong>
             * <p>Default resource group</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The resource group status.</p>
             * 
             * <strong>example:</strong>
             * <p>NORMAL</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public ConfigBriefResourceGroupDto build() {
                return new ConfigBriefResourceGroupDto(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListInstancesResponseBody} extends {@link TeaModel}
     *
     * <p>ListInstancesResponseBody</p>
     */
    public static class Creator extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        private Creator(Builder builder) {
            this.id = builder.id;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Creator create() {
            return builder().build();
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private String id; 
            private String name; 

            private Builder() {
            } 

            private Builder(Creator model) {
                this.id = model.id;
                this.name = model.name;
            } 

            /**
             * <p>The user ID.</p>
             * 
             * <strong>example:</strong>
             * <p>21313112</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The username.</p>
             * 
             * <strong>example:</strong>
             * <p>xx test</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public Creator build() {
                return new Creator(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListInstancesResponseBody} extends {@link TeaModel}
     *
     * <p>ListInstancesResponseBody</p>
     */
    public static class DirectoryConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Directory")
        private String directory;

        @com.aliyun.core.annotation.NameInMap("TreeNodeCategory")
        private Integer treeNodeCategory;

        private DirectoryConfig(Builder builder) {
            this.directory = builder.directory;
            this.treeNodeCategory = builder.treeNodeCategory;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DirectoryConfig create() {
            return builder().build();
        }

        /**
         * @return directory
         */
        public String getDirectory() {
            return this.directory;
        }

        /**
         * @return treeNodeCategory
         */
        public Integer getTreeNodeCategory() {
            return this.treeNodeCategory;
        }

        public static final class Builder {
            private String directory; 
            private Integer treeNodeCategory; 

            private Builder() {
            } 

            private Builder(DirectoryConfig model) {
                this.directory = model.directory;
                this.treeNodeCategory = model.treeNodeCategory;
            } 

            /**
             * <p>The directory path.</p>
             * 
             * <strong>example:</strong>
             * <p>/Default directory</p>
             */
            public Builder directory(String directory) {
                this.directory = directory;
                return this;
            }

            /**
             * <p>The menu tree type, which is consistent with the enumeration defined in the resource subdomain.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder treeNodeCategory(Integer treeNodeCategory) {
                this.treeNodeCategory = treeNodeCategory;
                return this;
            }

            public DirectoryConfig build() {
                return new DirectoryConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListInstancesResponseBody} extends {@link TeaModel}
     *
     * <p>ListInstancesResponseBody</p>
     */
    public static class Modifier extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        private Modifier(Builder builder) {
            this.id = builder.id;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Modifier create() {
            return builder().build();
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private String id; 
            private String name; 

            private Builder() {
            } 

            private Builder(Modifier model) {
                this.id = model.id;
                this.name = model.name;
            } 

            /**
             * <p>The username.</p>
             * 
             * <strong>example:</strong>
             * <p>21313112</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The username.</p>
             * 
             * <strong>example:</strong>
             * <p>xx test</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public Modifier build() {
                return new Modifier(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListInstancesResponseBody} extends {@link TeaModel}
     *
     * <p>ListInstancesResponseBody</p>
     */
    public static class NodeTaskTagList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("TagId")
        private Long tagId;

        @com.aliyun.core.annotation.NameInMap("TaskTagName")
        private String taskTagName;

        private NodeTaskTagList(Builder builder) {
            this.tagId = builder.tagId;
            this.taskTagName = builder.taskTagName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NodeTaskTagList create() {
            return builder().build();
        }

        /**
         * @return tagId
         */
        public Long getTagId() {
            return this.tagId;
        }

        /**
         * @return taskTagName
         */
        public String getTaskTagName() {
            return this.taskTagName;
        }

        public static final class Builder {
            private Long tagId; 
            private String taskTagName; 

            private Builder() {
            } 

            private Builder(NodeTaskTagList model) {
                this.tagId = model.tagId;
                this.taskTagName = model.taskTagName;
            } 

            /**
             * <p>The tag ID.</p>
             * 
             * <strong>example:</strong>
             * <p>123</p>
             */
            public Builder tagId(Long tagId) {
                this.tagId = tagId;
                return this;
            }

            /**
             * <p>The task tag name.</p>
             * 
             * <strong>example:</strong>
             * <p>Key task</p>
             */
            public Builder taskTagName(String taskTagName) {
                this.taskTagName = taskTagName;
                return this;
            }

            public NodeTaskTagList build() {
                return new NodeTaskTagList(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListInstancesResponseBody} extends {@link TeaModel}
     *
     * <p>ListInstancesResponseBody</p>
     */
    public static class OwnerList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        private OwnerList(Builder builder) {
            this.id = builder.id;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OwnerList create() {
            return builder().build();
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private String id; 
            private String name; 

            private Builder() {
            } 

            private Builder(OwnerList model) {
                this.id = model.id;
                this.name = model.name;
            } 

            /**
             * <p>The user ID.</p>
             * 
             * <strong>example:</strong>
             * <p>21313112</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The username.</p>
             * 
             * <strong>example:</strong>
             * <p>xx test</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public OwnerList build() {
                return new OwnerList(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListInstancesResponseBody} extends {@link TeaModel}
     *
     * <p>ListInstancesResponseBody</p>
     */
    public static class ProjectDTO extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ModeEnum")
        private String modeEnum;

        @com.aliyun.core.annotation.NameInMap("ProjectId")
        private Long projectId;

        @com.aliyun.core.annotation.NameInMap("ProjectName")
        private String projectName;

        @com.aliyun.core.annotation.NameInMap("ProjectNameCn")
        private String projectNameCn;

        @com.aliyun.core.annotation.NameInMap("ProjectType")
        private String projectType;

        private ProjectDTO(Builder builder) {
            this.modeEnum = builder.modeEnum;
            this.projectId = builder.projectId;
            this.projectName = builder.projectName;
            this.projectNameCn = builder.projectNameCn;
            this.projectType = builder.projectType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ProjectDTO create() {
            return builder().build();
        }

        /**
         * @return modeEnum
         */
        public String getModeEnum() {
            return this.modeEnum;
        }

        /**
         * @return projectId
         */
        public Long getProjectId() {
            return this.projectId;
        }

        /**
         * @return projectName
         */
        public String getProjectName() {
            return this.projectName;
        }

        /**
         * @return projectNameCn
         */
        public String getProjectNameCn() {
            return this.projectNameCn;
        }

        /**
         * @return projectType
         */
        public String getProjectType() {
            return this.projectType;
        }

        public static final class Builder {
            private String modeEnum; 
            private Long projectId; 
            private String projectName; 
            private String projectNameCn; 
            private String projectType; 

            private Builder() {
            } 

            private Builder(ProjectDTO model) {
                this.modeEnum = model.modeEnum;
                this.projectId = model.projectId;
                this.projectName = model.projectName;
                this.projectNameCn = model.projectNameCn;
                this.projectType = model.projectType;
            } 

            /**
             * <p>The project mode.</p>
             * 
             * <strong>example:</strong>
             * <p>DEV</p>
             */
            public Builder modeEnum(String modeEnum) {
                this.modeEnum = modeEnum;
                return this;
            }

            /**
             * <p>The project ID.</p>
             * 
             * <strong>example:</strong>
             * <p>123456789</p>
             */
            public Builder projectId(Long projectId) {
                this.projectId = projectId;
                return this;
            }

            /**
             * <p>The project name.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample project</p>
             */
            public Builder projectName(String projectName) {
                this.projectName = projectName;
                return this;
            }

            /**
             * <p>The Chinese project name.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample project</p>
             */
            public Builder projectNameCn(String projectNameCn) {
                this.projectNameCn = projectNameCn;
                return this;
            }

            /**
             * <p>The project type.</p>
             * 
             * <strong>example:</strong>
             * <p>NORMAL</p>
             */
            public Builder projectType(String projectType) {
                this.projectType = projectType;
                return this;
            }

            public ProjectDTO build() {
                return new ProjectDTO(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListInstancesResponseBody} extends {@link TeaModel}
     *
     * <p>ListInstancesResponseBody</p>
     */
    public static class NodeInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BizUnitId")
        private Long bizUnitId;

        @com.aliyun.core.annotation.NameInMap("BizUnitName")
        private String bizUnitName;

        @com.aliyun.core.annotation.NameInMap("BriefResourceGroupDto")
        private BriefResourceGroupDto briefResourceGroupDto;

        @com.aliyun.core.annotation.NameInMap("ConfigBriefResourceGroupDto")
        private ConfigBriefResourceGroupDto configBriefResourceGroupDto;

        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("Creator")
        private Creator creator;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("DirectoryConfig")
        private DirectoryConfig directoryConfig;

        @com.aliyun.core.annotation.NameInMap("DryRun")
        private Boolean dryRun;

        @com.aliyun.core.annotation.NameInMap("From")
        private String from;

        @com.aliyun.core.annotation.NameInMap("HasDev")
        private Boolean hasDev;

        @com.aliyun.core.annotation.NameInMap("HasProd")
        private Boolean hasProd;

        @com.aliyun.core.annotation.NameInMap("HttpPath")
        private String httpPath;

        @com.aliyun.core.annotation.NameInMap("Id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("LastModifiedTime")
        private String lastModifiedTime;

        @com.aliyun.core.annotation.NameInMap("Modifier")
        private Modifier modifier;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("NodeTaskTagList")
        private java.util.List<NodeTaskTagList> nodeTaskTagList;

        @com.aliyun.core.annotation.NameInMap("OutputTables")
        private java.util.List<String> outputTables;

        @com.aliyun.core.annotation.NameInMap("OwnerList")
        private java.util.List<OwnerList> ownerList;

        @com.aliyun.core.annotation.NameInMap("PriorityList")
        private java.util.List<String> priorityList;

        @com.aliyun.core.annotation.NameInMap("ProcessWays")
        private java.util.List<String> processWays;

        @com.aliyun.core.annotation.NameInMap("ProjectDTO")
        private ProjectDTO projectDTO;

        @com.aliyun.core.annotation.NameInMap("ResourceGroupList")
        private java.util.List<String> resourceGroupList;

        @com.aliyun.core.annotation.NameInMap("SchedulePaused")
        private Boolean schedulePaused;

        @com.aliyun.core.annotation.NameInMap("SchedulePeriodList")
        private java.util.List<String> schedulePeriodList;

        @com.aliyun.core.annotation.NameInMap("SourceSystems")
        private java.util.List<String> sourceSystems;

        @com.aliyun.core.annotation.NameInMap("SubDetailType")
        private String subDetailType;

        @com.aliyun.core.annotation.NameInMap("Tag")
        private String tag;

        @com.aliyun.core.annotation.NameInMap("TaskGroup")
        private String taskGroup;

        @com.aliyun.core.annotation.NameInMap("TaskTagIdList")
        private java.util.List<Long> taskTagIdList;

        @com.aliyun.core.annotation.NameInMap("Tenant")
        private Long tenant;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private NodeInfo(Builder builder) {
            this.bizUnitId = builder.bizUnitId;
            this.bizUnitName = builder.bizUnitName;
            this.briefResourceGroupDto = builder.briefResourceGroupDto;
            this.configBriefResourceGroupDto = builder.configBriefResourceGroupDto;
            this.createTime = builder.createTime;
            this.creator = builder.creator;
            this.description = builder.description;
            this.directoryConfig = builder.directoryConfig;
            this.dryRun = builder.dryRun;
            this.from = builder.from;
            this.hasDev = builder.hasDev;
            this.hasProd = builder.hasProd;
            this.httpPath = builder.httpPath;
            this.id = builder.id;
            this.lastModifiedTime = builder.lastModifiedTime;
            this.modifier = builder.modifier;
            this.name = builder.name;
            this.nodeTaskTagList = builder.nodeTaskTagList;
            this.outputTables = builder.outputTables;
            this.ownerList = builder.ownerList;
            this.priorityList = builder.priorityList;
            this.processWays = builder.processWays;
            this.projectDTO = builder.projectDTO;
            this.resourceGroupList = builder.resourceGroupList;
            this.schedulePaused = builder.schedulePaused;
            this.schedulePeriodList = builder.schedulePeriodList;
            this.sourceSystems = builder.sourceSystems;
            this.subDetailType = builder.subDetailType;
            this.tag = builder.tag;
            this.taskGroup = builder.taskGroup;
            this.taskTagIdList = builder.taskTagIdList;
            this.tenant = builder.tenant;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NodeInfo create() {
            return builder().build();
        }

        /**
         * @return bizUnitId
         */
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        /**
         * @return bizUnitName
         */
        public String getBizUnitName() {
            return this.bizUnitName;
        }

        /**
         * @return briefResourceGroupDto
         */
        public BriefResourceGroupDto getBriefResourceGroupDto() {
            return this.briefResourceGroupDto;
        }

        /**
         * @return configBriefResourceGroupDto
         */
        public ConfigBriefResourceGroupDto getConfigBriefResourceGroupDto() {
            return this.configBriefResourceGroupDto;
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return creator
         */
        public Creator getCreator() {
            return this.creator;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return directoryConfig
         */
        public DirectoryConfig getDirectoryConfig() {
            return this.directoryConfig;
        }

        /**
         * @return dryRun
         */
        public Boolean getDryRun() {
            return this.dryRun;
        }

        /**
         * @return from
         */
        public String getFrom() {
            return this.from;
        }

        /**
         * @return hasDev
         */
        public Boolean getHasDev() {
            return this.hasDev;
        }

        /**
         * @return hasProd
         */
        public Boolean getHasProd() {
            return this.hasProd;
        }

        /**
         * @return httpPath
         */
        public String getHttpPath() {
            return this.httpPath;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return lastModifiedTime
         */
        public String getLastModifiedTime() {
            return this.lastModifiedTime;
        }

        /**
         * @return modifier
         */
        public Modifier getModifier() {
            return this.modifier;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return nodeTaskTagList
         */
        public java.util.List<NodeTaskTagList> getNodeTaskTagList() {
            return this.nodeTaskTagList;
        }

        /**
         * @return outputTables
         */
        public java.util.List<String> getOutputTables() {
            return this.outputTables;
        }

        /**
         * @return ownerList
         */
        public java.util.List<OwnerList> getOwnerList() {
            return this.ownerList;
        }

        /**
         * @return priorityList
         */
        public java.util.List<String> getPriorityList() {
            return this.priorityList;
        }

        /**
         * @return processWays
         */
        public java.util.List<String> getProcessWays() {
            return this.processWays;
        }

        /**
         * @return projectDTO
         */
        public ProjectDTO getProjectDTO() {
            return this.projectDTO;
        }

        /**
         * @return resourceGroupList
         */
        public java.util.List<String> getResourceGroupList() {
            return this.resourceGroupList;
        }

        /**
         * @return schedulePaused
         */
        public Boolean getSchedulePaused() {
            return this.schedulePaused;
        }

        /**
         * @return schedulePeriodList
         */
        public java.util.List<String> getSchedulePeriodList() {
            return this.schedulePeriodList;
        }

        /**
         * @return sourceSystems
         */
        public java.util.List<String> getSourceSystems() {
            return this.sourceSystems;
        }

        /**
         * @return subDetailType
         */
        public String getSubDetailType() {
            return this.subDetailType;
        }

        /**
         * @return tag
         */
        public String getTag() {
            return this.tag;
        }

        /**
         * @return taskGroup
         */
        public String getTaskGroup() {
            return this.taskGroup;
        }

        /**
         * @return taskTagIdList
         */
        public java.util.List<Long> getTaskTagIdList() {
            return this.taskTagIdList;
        }

        /**
         * @return tenant
         */
        public Long getTenant() {
            return this.tenant;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private Long bizUnitId; 
            private String bizUnitName; 
            private BriefResourceGroupDto briefResourceGroupDto; 
            private ConfigBriefResourceGroupDto configBriefResourceGroupDto; 
            private String createTime; 
            private Creator creator; 
            private String description; 
            private DirectoryConfig directoryConfig; 
            private Boolean dryRun; 
            private String from; 
            private Boolean hasDev; 
            private Boolean hasProd; 
            private String httpPath; 
            private String id; 
            private String lastModifiedTime; 
            private Modifier modifier; 
            private String name; 
            private java.util.List<NodeTaskTagList> nodeTaskTagList; 
            private java.util.List<String> outputTables; 
            private java.util.List<OwnerList> ownerList; 
            private java.util.List<String> priorityList; 
            private java.util.List<String> processWays; 
            private ProjectDTO projectDTO; 
            private java.util.List<String> resourceGroupList; 
            private Boolean schedulePaused; 
            private java.util.List<String> schedulePeriodList; 
            private java.util.List<String> sourceSystems; 
            private String subDetailType; 
            private String tag; 
            private String taskGroup; 
            private java.util.List<Long> taskTagIdList; 
            private Long tenant; 
            private String type; 

            private Builder() {
            } 

            private Builder(NodeInfo model) {
                this.bizUnitId = model.bizUnitId;
                this.bizUnitName = model.bizUnitName;
                this.briefResourceGroupDto = model.briefResourceGroupDto;
                this.configBriefResourceGroupDto = model.configBriefResourceGroupDto;
                this.createTime = model.createTime;
                this.creator = model.creator;
                this.description = model.description;
                this.directoryConfig = model.directoryConfig;
                this.dryRun = model.dryRun;
                this.from = model.from;
                this.hasDev = model.hasDev;
                this.hasProd = model.hasProd;
                this.httpPath = model.httpPath;
                this.id = model.id;
                this.lastModifiedTime = model.lastModifiedTime;
                this.modifier = model.modifier;
                this.name = model.name;
                this.nodeTaskTagList = model.nodeTaskTagList;
                this.outputTables = model.outputTables;
                this.ownerList = model.ownerList;
                this.priorityList = model.priorityList;
                this.processWays = model.processWays;
                this.projectDTO = model.projectDTO;
                this.resourceGroupList = model.resourceGroupList;
                this.schedulePaused = model.schedulePaused;
                this.schedulePeriodList = model.schedulePeriodList;
                this.sourceSystems = model.sourceSystems;
                this.subDetailType = model.subDetailType;
                this.tag = model.tag;
                this.taskGroup = model.taskGroup;
                this.taskTagIdList = model.taskTagIdList;
                this.tenant = model.tenant;
                this.type = model.type;
            } 

            /**
             * <p>The business unit ID.</p>
             * 
             * <strong>example:</strong>
             * <p>123</p>
             */
            public Builder bizUnitId(Long bizUnitId) {
                this.bizUnitId = bizUnitId;
                return this;
            }

            /**
             * <p>The business unit.</p>
             * 
             * <strong>example:</strong>
             * <p>xx test</p>
             */
            public Builder bizUnitName(String bizUnitName) {
                this.bizUnitName = bizUnitName;
                return this;
            }

            /**
             * <p>The resource group information.</p>
             */
            public Builder briefResourceGroupDto(BriefResourceGroupDto briefResourceGroupDto) {
                this.briefResourceGroupDto = briefResourceGroupDto;
                return this;
            }

            /**
             * <p>The configured resource group information.</p>
             */
            public Builder configBriefResourceGroupDto(ConfigBriefResourceGroupDto configBriefResourceGroupDto) {
                this.configBriefResourceGroupDto = configBriefResourceGroupDto;
                return this;
            }

            /**
             * <p>The creation time in the YYYY-MM-DD HH:mm:ss format.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-05-30 16:47:13</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The creator of the node.</p>
             */
            public Builder creator(Creator creator) {
                this.creator = creator;
                return this;
            }

            /**
             * <p>The description of the node.</p>
             * 
             * <strong>example:</strong>
             * <p>xx test</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The directory configuration.</p>
             */
            public Builder directoryConfig(DirectoryConfig directoryConfig) {
                this.directoryConfig = directoryConfig;
                return this;
            }

            /**
             * <p>Specifies whether dry-run mode is enabled.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder dryRun(Boolean dryRun) {
                this.dryRun = dryRun;
                return this;
            }

            /**
             * <p>The source of the node.</p>
             * 
             * <strong>example:</strong>
             * <p>DATA_PROCES</p>
             */
            public Builder from(String from) {
                this.from = from;
                return this;
            }

            /**
             * <p>Specifies whether the development environment is available.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder hasDev(Boolean hasDev) {
                this.hasDev = hasDev;
                return this;
            }

            /**
             * <p>Specifies whether the production environment is available.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder hasProd(Boolean hasProd) {
                this.hasProd = hasProd;
                return this;
            }

            /**
             * <p>HTTP path</p>
             * 
             * <strong>example:</strong>
             * <p>/api/example</p>
             */
            public Builder httpPath(String httpPath) {
                this.httpPath = httpPath;
                return this;
            }

            /**
             * <p>The node ID.</p>
             * 
             * <strong>example:</strong>
             * <p>n_132331</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The last modified time.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-05-30 16:47:13</p>
             */
            public Builder lastModifiedTime(String lastModifiedTime) {
                this.lastModifiedTime = lastModifiedTime;
                return this;
            }

            /**
             * <p>The modifier.</p>
             */
            public Builder modifier(Modifier modifier) {
                this.modifier = modifier;
                return this;
            }

            /**
             * <p>The name of the node.</p>
             * 
             * <strong>example:</strong>
             * <p>xx test</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The task tag list.</p>
             */
            public Builder nodeTaskTagList(java.util.List<NodeTaskTagList> nodeTaskTagList) {
                this.nodeTaskTagList = nodeTaskTagList;
                return this;
            }

            /**
             * <p>The output table information.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;project.schema.table&quot;]</p>
             */
            public Builder outputTables(java.util.List<String> outputTables) {
                this.outputTables = outputTables;
                return this;
            }

            /**
             * <p>The owner.</p>
             */
            public Builder ownerList(java.util.List<OwnerList> ownerList) {
                this.ownerList = ownerList;
                return this;
            }

            /**
             * <p>The priorities. Valid values:</p>
             * <ul>
             * <li>HIGHEST</li>
             * <li>HIGH</li>
             * <li>MIDDLE</li>
             * <li>LOW</li>
             * <li>LOWEST</li>
             * </ul>
             */
            public Builder priorityList(java.util.List<String> priorityList) {
                this.priorityList = priorityList;
                return this;
            }

            /**
             * <p>The processing method.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;SQL&quot;]</p>
             */
            public Builder processWays(java.util.List<String> processWays) {
                this.processWays = processWays;
                return this;
            }

            /**
             * <p>The project information.</p>
             */
            public Builder projectDTO(ProjectDTO projectDTO) {
                this.projectDTO = projectDTO;
                return this;
            }

            /**
             * <p>The resource groups used for running the node.</p>
             */
            public Builder resourceGroupList(java.util.List<String> resourceGroupList) {
                this.resourceGroupList = resourceGroupList;
                return this;
            }

            /**
             * <p>Specifies whether scheduling is paused.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder schedulePaused(Boolean schedulePaused) {
                this.schedulePaused = schedulePaused;
                return this;
            }

            /**
             * <p>The scheduling period.</p>
             */
            public Builder schedulePeriodList(java.util.List<String> schedulePeriodList) {
                this.schedulePeriodList = schedulePeriodList;
                return this;
            }

            /**
             * <p>The source systems.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;ODPS&quot;]</p>
             */
            public Builder sourceSystems(java.util.List<String> sourceSystems) {
                this.sourceSystems = sourceSystems;
                return this;
            }

            /**
             * <p>The sub-business types. Valid values:</p>
             * <ul>
             * <li>MAX_COMPUTE_SQL</li>
             * <li>HIVE_SQL</li>
             * <li>SHELL</li>
             * <li>PYTHON</li>
             * <li>ONE_SERVICE_SQL</li>
             * <li>DATABASE_SQL</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>SHELL</p>
             */
            public Builder subDetailType(String subDetailType) {
                this.subDetailType = subDetailType;
                return this;
            }

            /**
             * <p>The tag information.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;originalTaskTag&quot;:&quot;mode=NORMAL&quot;}</p>
             */
            public Builder tag(String tag) {
                this.tag = tag;
                return this;
            }

            /**
             * <p>The task group.</p>
             * 
             * <strong>example:</strong>
             * <p>Default task group</p>
             */
            public Builder taskGroup(String taskGroup) {
                this.taskGroup = taskGroup;
                return this;
            }

            /**
             * <p>The task tag ID list.</p>
             * 
             * <strong>example:</strong>
             * <p>[123]</p>
             */
            public Builder taskTagIdList(java.util.List<Long> taskTagIdList) {
                this.taskTagIdList = taskTagIdList;
                return this;
            }

            /**
             * <p>The tenant ID.</p>
             * 
             * <strong>example:</strong>
             * <p>30001011</p>
             */
            public Builder tenant(Long tenant) {
                this.tenant = tenant;
                return this;
            }

            /**
             * <p>The business type of the node. Valid values:</p>
             * <ul>
             * <li>SCRIPT: script</li>
             * <li>LOGICAL_TABLE: logical table</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>DATA_PROCES</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public NodeInfo build() {
                return new NodeInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListInstancesResponseBody} extends {@link TeaModel}
     *
     * <p>ListInstancesResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AutoRetryTimes")
        private Integer autoRetryTimes;

        @com.aliyun.core.annotation.NameInMap("BelongBaselineName")
        private java.util.List<String> belongBaselineName;

        @com.aliyun.core.annotation.NameInMap("BizDate")
        private String bizDate;

        @com.aliyun.core.annotation.NameInMap("DueTime")
        private String dueTime;

        @com.aliyun.core.annotation.NameInMap("Duration")
        private String duration;

        @com.aliyun.core.annotation.NameInMap("EndExecuteTime")
        private Long endExecuteTime;

        @com.aliyun.core.annotation.NameInMap("ExtendInfo")
        private String extendInfo;

        @com.aliyun.core.annotation.NameInMap("HasRelatedBaseline")
        private Boolean hasRelatedBaseline;

        @com.aliyun.core.annotation.NameInMap("Id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("InNonSchedulePeriod")
        private Boolean inNonSchedulePeriod;

        @com.aliyun.core.annotation.NameInMap("Index")
        private Integer index;

        @com.aliyun.core.annotation.NameInMap("NodeInfo")
        private NodeInfo nodeInfo;

        @com.aliyun.core.annotation.NameInMap("RetryTimes")
        private Integer retryTimes;

        @com.aliyun.core.annotation.NameInMap("ScheduleInPeriod")
        private java.util.List<String> scheduleInPeriod;

        @com.aliyun.core.annotation.NameInMap("StartExecuteTime")
        private Long startExecuteTime;

        @com.aliyun.core.annotation.NameInMap("StatusList")
        private java.util.List<String> statusList;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private Data(Builder builder) {
            this.autoRetryTimes = builder.autoRetryTimes;
            this.belongBaselineName = builder.belongBaselineName;
            this.bizDate = builder.bizDate;
            this.dueTime = builder.dueTime;
            this.duration = builder.duration;
            this.endExecuteTime = builder.endExecuteTime;
            this.extendInfo = builder.extendInfo;
            this.hasRelatedBaseline = builder.hasRelatedBaseline;
            this.id = builder.id;
            this.inNonSchedulePeriod = builder.inNonSchedulePeriod;
            this.index = builder.index;
            this.nodeInfo = builder.nodeInfo;
            this.retryTimes = builder.retryTimes;
            this.scheduleInPeriod = builder.scheduleInPeriod;
            this.startExecuteTime = builder.startExecuteTime;
            this.statusList = builder.statusList;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return autoRetryTimes
         */
        public Integer getAutoRetryTimes() {
            return this.autoRetryTimes;
        }

        /**
         * @return belongBaselineName
         */
        public java.util.List<String> getBelongBaselineName() {
            return this.belongBaselineName;
        }

        /**
         * @return bizDate
         */
        public String getBizDate() {
            return this.bizDate;
        }

        /**
         * @return dueTime
         */
        public String getDueTime() {
            return this.dueTime;
        }

        /**
         * @return duration
         */
        public String getDuration() {
            return this.duration;
        }

        /**
         * @return endExecuteTime
         */
        public Long getEndExecuteTime() {
            return this.endExecuteTime;
        }

        /**
         * @return extendInfo
         */
        public String getExtendInfo() {
            return this.extendInfo;
        }

        /**
         * @return hasRelatedBaseline
         */
        public Boolean getHasRelatedBaseline() {
            return this.hasRelatedBaseline;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return inNonSchedulePeriod
         */
        public Boolean getInNonSchedulePeriod() {
            return this.inNonSchedulePeriod;
        }

        /**
         * @return index
         */
        public Integer getIndex() {
            return this.index;
        }

        /**
         * @return nodeInfo
         */
        public NodeInfo getNodeInfo() {
            return this.nodeInfo;
        }

        /**
         * @return retryTimes
         */
        public Integer getRetryTimes() {
            return this.retryTimes;
        }

        /**
         * @return scheduleInPeriod
         */
        public java.util.List<String> getScheduleInPeriod() {
            return this.scheduleInPeriod;
        }

        /**
         * @return startExecuteTime
         */
        public Long getStartExecuteTime() {
            return this.startExecuteTime;
        }

        /**
         * @return statusList
         */
        public java.util.List<String> getStatusList() {
            return this.statusList;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private Integer autoRetryTimes; 
            private java.util.List<String> belongBaselineName; 
            private String bizDate; 
            private String dueTime; 
            private String duration; 
            private Long endExecuteTime; 
            private String extendInfo; 
            private Boolean hasRelatedBaseline; 
            private String id; 
            private Boolean inNonSchedulePeriod; 
            private Integer index; 
            private NodeInfo nodeInfo; 
            private Integer retryTimes; 
            private java.util.List<String> scheduleInPeriod; 
            private Long startExecuteTime; 
            private java.util.List<String> statusList; 
            private String type; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.autoRetryTimes = model.autoRetryTimes;
                this.belongBaselineName = model.belongBaselineName;
                this.bizDate = model.bizDate;
                this.dueTime = model.dueTime;
                this.duration = model.duration;
                this.endExecuteTime = model.endExecuteTime;
                this.extendInfo = model.extendInfo;
                this.hasRelatedBaseline = model.hasRelatedBaseline;
                this.id = model.id;
                this.inNonSchedulePeriod = model.inNonSchedulePeriod;
                this.index = model.index;
                this.nodeInfo = model.nodeInfo;
                this.retryTimes = model.retryTimes;
                this.scheduleInPeriod = model.scheduleInPeriod;
                this.startExecuteTime = model.startExecuteTime;
                this.statusList = model.statusList;
                this.type = model.type;
            } 

            /**
             * <p>The number of automatic retries by the system.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder autoRetryTimes(Integer autoRetryTimes) {
                this.autoRetryTimes = autoRetryTimes;
                return this;
            }

            /**
             * <p>The name of the baseline to which the instance belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;基线A&quot;]</p>
             */
            public Builder belongBaselineName(java.util.List<String> belongBaselineName) {
                this.belongBaselineName = belongBaselineName;
                return this;
            }

            /**
             * <p>The business date. The format is YYYY-MM-DD.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-05-30</p>
             */
            public Builder bizDate(String bizDate) {
                this.bizDate = bizDate;
                return this;
            }

            /**
             * <p>The scheduled time. The format is YYYY-MM-DD HH:mm:ss.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-05-30 16:47:13</p>
             */
            public Builder dueTime(String dueTime) {
                this.dueTime = dueTime;
                return this;
            }

            /**
             * <p>The execution duration, in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>60s</p>
             */
            public Builder duration(String duration) {
                this.duration = duration;
                return this;
            }

            /**
             * <p>The execution end time.</p>
             * 
             * <strong>example:</strong>
             * <p>1767323105000</p>
             */
            public Builder endExecuteTime(Long endExecuteTime) {
                this.endExecuteTime = endExecuteTime;
                return this;
            }

            /**
             * <p>The node extension information, which includes specific information for instances of different business systems, such as the file ID of a pipeline, whether a logical table is a hierarchy dimension, mid node information, and the instance output name.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;originalTaskTag&quot;:&quot;fileId=7879062140670328&quot;,&quot;env&quot;:&quot;prod&quot;,&quot;sop_output_name&quot;:[&quot;yn08zs2l6ak86ie53asam81k82cgm3x3&quot;],&quot;fileId&quot;:&quot;7879062140670328&quot;}</p>
             */
            public Builder extendInfo(String extendInfo) {
                this.extendInfo = extendInfo;
                return this;
            }

            /**
             * <p>Indicates whether a related baseline exists.</p>
             */
            public Builder hasRelatedBaseline(Boolean hasRelatedBaseline) {
                this.hasRelatedBaseline = hasRelatedBaseline;
                return this;
            }

            /**
             * <p>The instance ID.</p>
             * 
             * <strong>example:</strong>
             * <p>t_23231</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>Indicates whether the instance is a daily instance in a non-scheduling period.</p>
             */
            public Builder inNonSchedulePeriod(Boolean inNonSchedulePeriod) {
                this.inNonSchedulePeriod = inNonSchedulePeriod;
                return this;
            }

            /**
             * <p>The sequence number of the hourly or minutely instance.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder index(Integer index) {
                this.index = index;
                return this;
            }

            /**
             * <p>The node details.</p>
             */
            public Builder nodeInfo(NodeInfo nodeInfo) {
                this.nodeInfo = nodeInfo;
                return this;
            }

            /**
             * <p>The number of retries, which is equal to the number of runs minus one.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder retryTimes(Integer retryTimes) {
                this.retryTimes = retryTimes;
                return this;
            }

            /**
             * <p>Indicates whether the instance is scheduled within a scheduling period. The elements are true or false strings.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;true&quot;]</p>
             */
            public Builder scheduleInPeriod(java.util.List<String> scheduleInPeriod) {
                this.scheduleInPeriod = scheduleInPeriod;
                return this;
            }

            /**
             * <p>The execution start time.</p>
             * 
             * <strong>example:</strong>
             * <p>1767323045000</p>
             */
            public Builder startExecuteTime(Long startExecuteTime) {
                this.startExecuteTime = startExecuteTime;
                return this;
            }

            /**
             * <p>The instance status.</p>
             */
            public Builder statusList(java.util.List<String> statusList) {
                this.statusList = statusList;
                return this;
            }

            /**
             * <p>The type of the instance, such as data backfill, periodic, or manual.</p>
             * 
             * <strong>example:</strong>
             * <p>NORMAL</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListInstancesResponseBody} extends {@link TeaModel}
     *
     * <p>ListInstancesResponseBody</p>
     */
    public static class PageResult extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Data")
        private java.util.List<Data> data;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private Integer totalCount;

        private PageResult(Builder builder) {
            this.data = builder.data;
            this.totalCount = builder.totalCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PageResult create() {
            return builder().build();
        }

        /**
         * @return data
         */
        public java.util.List<Data> getData() {
            return this.data;
        }

        /**
         * @return totalCount
         */
        public Integer getTotalCount() {
            return this.totalCount;
        }

        public static final class Builder {
            private java.util.List<Data> data; 
            private Integer totalCount; 

            private Builder() {
            } 

            private Builder(PageResult model) {
                this.data = model.data;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The paginated records.</p>
             */
            public Builder data(java.util.List<Data> data) {
                this.data = data;
                return this;
            }

            /**
             * <p>The total number of records.</p>
             * 
             * <strong>example:</strong>
             * <p>107</p>
             */
            public Builder totalCount(Integer totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            public PageResult build() {
                return new PageResult(this);
            } 

        } 

    }
}
