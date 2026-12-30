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
 * {@link ListComputeSourcesResponseBody} extends {@link TeaModel}
 *
 * <p>ListComputeSourcesResponseBody</p>
 */
public class ListComputeSourcesResponseBody extends TeaModel {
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

    private ListComputeSourcesResponseBody(Builder builder) {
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

    public static ListComputeSourcesResponseBody create() {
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

        private Builder(ListComputeSourcesResponseBody model) {
            this.code = model.code;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.pageResult = model.pageResult;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The backend response code.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The HTTP status code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The backend exception details.</p>
         * 
         * <strong>example:</strong>
         * <p>internal error</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The paging query result.</p>
         */
        public Builder pageResult(PageResult pageResult) {
            this.pageResult = pageResult;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>82E78D6B-AA8F-1FEF-8AA3-5C9DA2A79140</p>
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

        public ListComputeSourcesResponseBody build() {
            return new ListComputeSourcesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListComputeSourcesResponseBody} extends {@link TeaModel}
     *
     * <p>ListComputeSourcesResponseBody</p>
     */
    public static class ConfigList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private ConfigList(Builder builder) {
            this.key = builder.key;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ConfigList create() {
            return builder().build();
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String key; 
            private String value; 

            private Builder() {
            } 

            private Builder(ConfigList model) {
                this.key = model.key;
                this.value = model.value;
            } 

            /**
             * <p>The name of the configuration item.</p>
             * 
             * <strong>example:</strong>
             * <p>database</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The value of the configuration item.</p>
             * 
             * <strong>example:</strong>
             * <p>analytics</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public ConfigList build() {
                return new ConfigList(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListComputeSourcesResponseBody} extends {@link TeaModel}
     *
     * <p>ListComputeSourcesResponseBody</p>
     */
    public static class ComputeSourceList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BindProject")
        private Boolean bindProject;

        @com.aliyun.core.annotation.NameInMap("BindProjectId")
        private Long bindProjectId;

        @com.aliyun.core.annotation.NameInMap("BindProjectName")
        private String bindProjectName;

        @com.aliyun.core.annotation.NameInMap("ConfigList")
        private java.util.List<ConfigList> configList;

        @com.aliyun.core.annotation.NameInMap("Creator")
        private String creator;

        @com.aliyun.core.annotation.NameInMap("CreatorName")
        private String creatorName;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("DisplayName")
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("GmtCreate")
        private String gmtCreate;

        @com.aliyun.core.annotation.NameInMap("GmtModified")
        private String gmtModified;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Owner")
        private String owner;

        @com.aliyun.core.annotation.NameInMap("OwnerName")
        private String ownerName;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private ComputeSourceList(Builder builder) {
            this.bindProject = builder.bindProject;
            this.bindProjectId = builder.bindProjectId;
            this.bindProjectName = builder.bindProjectName;
            this.configList = builder.configList;
            this.creator = builder.creator;
            this.creatorName = builder.creatorName;
            this.description = builder.description;
            this.displayName = builder.displayName;
            this.gmtCreate = builder.gmtCreate;
            this.gmtModified = builder.gmtModified;
            this.id = builder.id;
            this.name = builder.name;
            this.owner = builder.owner;
            this.ownerName = builder.ownerName;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ComputeSourceList create() {
            return builder().build();
        }

        /**
         * @return bindProject
         */
        public Boolean getBindProject() {
            return this.bindProject;
        }

        /**
         * @return bindProjectId
         */
        public Long getBindProjectId() {
            return this.bindProjectId;
        }

        /**
         * @return bindProjectName
         */
        public String getBindProjectName() {
            return this.bindProjectName;
        }

        /**
         * @return configList
         */
        public java.util.List<ConfigList> getConfigList() {
            return this.configList;
        }

        /**
         * @return creator
         */
        public String getCreator() {
            return this.creator;
        }

        /**
         * @return creatorName
         */
        public String getCreatorName() {
            return this.creatorName;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return displayName
         */
        public String getDisplayName() {
            return this.displayName;
        }

        /**
         * @return gmtCreate
         */
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        /**
         * @return gmtModified
         */
        public String getGmtModified() {
            return this.gmtModified;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return owner
         */
        public String getOwner() {
            return this.owner;
        }

        /**
         * @return ownerName
         */
        public String getOwnerName() {
            return this.ownerName;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private Boolean bindProject; 
            private Long bindProjectId; 
            private String bindProjectName; 
            private java.util.List<ConfigList> configList; 
            private String creator; 
            private String creatorName; 
            private String description; 
            private String displayName; 
            private String gmtCreate; 
            private String gmtModified; 
            private Long id; 
            private String name; 
            private String owner; 
            private String ownerName; 
            private String type; 

            private Builder() {
            } 

            private Builder(ComputeSourceList model) {
                this.bindProject = model.bindProject;
                this.bindProjectId = model.bindProjectId;
                this.bindProjectName = model.bindProjectName;
                this.configList = model.configList;
                this.creator = model.creator;
                this.creatorName = model.creatorName;
                this.description = model.description;
                this.displayName = model.displayName;
                this.gmtCreate = model.gmtCreate;
                this.gmtModified = model.gmtModified;
                this.id = model.id;
                this.name = model.name;
                this.owner = model.owner;
                this.ownerName = model.ownerName;
                this.type = model.type;
            } 

            /**
             * <p>Specifies whether the compute source is bound to a project.</p>
             */
            public Builder bindProject(Boolean bindProject) {
                this.bindProject = bindProject;
                return this;
            }

            /**
             * <p>The ID of the bound project.</p>
             * 
             * <strong>example:</strong>
             * <p>10132131111</p>
             */
            public Builder bindProjectId(Long bindProjectId) {
                this.bindProjectId = bindProjectId;
                return this;
            }

            /**
             * <p>The name of the bound project.</p>
             * 
             * <strong>example:</strong>
             * <p>testPrj</p>
             */
            public Builder bindProjectName(String bindProjectName) {
                this.bindProjectName = bindProjectName;
                return this;
            }

            /**
             * <p>The effective configurations of the compute source. Requires tenant-level configuration viewing permissions. Credentials such as passwords and keys are masked. Provide the target credentials when copying.</p>
             */
            public Builder configList(java.util.List<ConfigList> configList) {
                this.configList = configList;
                return this;
            }

            /**
             * <p>The creator.</p>
             * 
             * <strong>example:</strong>
             * <p>30012211</p>
             */
            public Builder creator(String creator) {
                this.creator = creator;
                return this;
            }

            /**
             * <p>The creator.</p>
             * 
             * <strong>example:</strong>
             * <p>Zhang San</p>
             */
            public Builder creatorName(String creatorName) {
                this.creatorName = creatorName;
                return this;
            }

            /**
             * <p>The description.</p>
             * 
             * <strong>example:</strong>
             * <p>test</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The display name.</p>
             * 
             * <strong>example:</strong>
             * <p>test1011</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>The creation time. Format: yyyy-MM-dd HH:mm:ss.</p>
             * 
             * <strong>example:</strong>
             * <p>2025-06-30 08:00:00</p>
             */
            public Builder gmtCreate(String gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The update time. Format: yyyy-MM-dd HH:mm:ss.</p>
             * 
             * <strong>example:</strong>
             * <p>2025-06-30 08:00:00</p>
             */
            public Builder gmtModified(String gmtModified) {
                this.gmtModified = gmtModified;
                return this;
            }

            /**
             * <p>The ID of the compute source.</p>
             * 
             * <strong>example:</strong>
             * <p>102111</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The name of the compute source.</p>
             * 
             * <strong>example:</strong>
             * <p>test1011</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The owner of the compute source.</p>
             * 
             * <strong>example:</strong>
             * <p>30012211</p>
             */
            public Builder owner(String owner) {
                this.owner = owner;
                return this;
            }

            /**
             * <p>The owner of the compute source.</p>
             * 
             * <strong>example:</strong>
             * <p>Zhang San</p>
             */
            public Builder ownerName(String ownerName) {
                this.ownerName = ownerName;
                return this;
            }

            /**
             * <p>The compute source type.</p>
             * 
             * <strong>example:</strong>
             * <p>MaxCompute</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public ComputeSourceList build() {
                return new ComputeSourceList(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListComputeSourcesResponseBody} extends {@link TeaModel}
     *
     * <p>ListComputeSourcesResponseBody</p>
     */
    public static class PageResult extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ComputeSourceList")
        private java.util.List<ComputeSourceList> computeSourceList;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private Integer totalCount;

        private PageResult(Builder builder) {
            this.computeSourceList = builder.computeSourceList;
            this.totalCount = builder.totalCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PageResult create() {
            return builder().build();
        }

        /**
         * @return computeSourceList
         */
        public java.util.List<ComputeSourceList> getComputeSourceList() {
            return this.computeSourceList;
        }

        /**
         * @return totalCount
         */
        public Integer getTotalCount() {
            return this.totalCount;
        }

        public static final class Builder {
            private java.util.List<ComputeSourceList> computeSourceList; 
            private Integer totalCount; 

            private Builder() {
            } 

            private Builder(PageResult model) {
                this.computeSourceList = model.computeSourceList;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The list of compute sources.</p>
             */
            public Builder computeSourceList(java.util.List<ComputeSourceList> computeSourceList) {
                this.computeSourceList = computeSourceList;
                return this;
            }

            /**
             * <p>The total number of records.</p>
             * 
             * <strong>example:</strong>
             * <p>68</p>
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
