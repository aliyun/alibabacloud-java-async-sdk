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
 * {@link GetComputeSourceResponseBody} extends {@link TeaModel}
 *
 * <p>GetComputeSourceResponseBody</p>
 */
public class GetComputeSourceResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("ComputeSourceInfo")
    private ComputeSourceInfo computeSourceInfo;

    @com.aliyun.core.annotation.NameInMap("HttpStatusCode")
    private Integer httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private GetComputeSourceResponseBody(Builder builder) {
        this.code = builder.code;
        this.computeSourceInfo = builder.computeSourceInfo;
        this.httpStatusCode = builder.httpStatusCode;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetComputeSourceResponseBody create() {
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
     * @return computeSourceInfo
     */
    public ComputeSourceInfo getComputeSourceInfo() {
        return this.computeSourceInfo;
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
        private ComputeSourceInfo computeSourceInfo; 
        private Integer httpStatusCode; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(GetComputeSourceResponseBody model) {
            this.code = model.code;
            this.computeSourceInfo = model.computeSourceInfo;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The error code of the request. OK indicates that the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The compute source details.</p>
         */
        public Builder computeSourceInfo(ComputeSourceInfo computeSourceInfo) {
            this.computeSourceInfo = computeSourceInfo;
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
         * <p>The error message of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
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
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public GetComputeSourceResponseBody build() {
            return new GetComputeSourceResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetComputeSourceResponseBody} extends {@link TeaModel}
     *
     * <p>GetComputeSourceResponseBody</p>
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
     * {@link GetComputeSourceResponseBody} extends {@link TeaModel}
     *
     * <p>GetComputeSourceResponseBody</p>
     */
    public static class ComputeSourceInfo extends TeaModel {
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

        private ComputeSourceInfo(Builder builder) {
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

        public static ComputeSourceInfo create() {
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

            private Builder(ComputeSourceInfo model) {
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
             * <p>Indicates whether the compute source is bound to a project.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder bindProject(Boolean bindProject) {
                this.bindProject = bindProject;
                return this;
            }

            /**
             * <p>The ID of the bound project.</p>
             * 
             * <strong>example:</strong>
             * <p>10101101</p>
             */
            public Builder bindProjectId(Long bindProjectId) {
                this.bindProjectId = bindProjectId;
                return this;
            }

            /**
             * <p>The name of the bound project.</p>
             * 
             * <strong>example:</strong>
             * <p>dp_mctest</p>
             */
            public Builder bindProjectName(String bindProjectName) {
                this.bindProjectName = bindProjectName;
                return this;
            }

            /**
             * <p>The effective configurations of the compute source. Viewing these configurations requires tenant-level permissions. Credentials such as passwords and keys are masked. Provide the target credentials when copying.</p>
             */
            public Builder configList(java.util.List<ConfigList> configList) {
                this.configList = configList;
                return this;
            }

            /**
             * <p>The ID of the compute source creator.</p>
             * 
             * <strong>example:</strong>
             * <p>101101</p>
             */
            public Builder creator(String creator) {
                this.creator = creator;
                return this;
            }

            /**
             * <p>The name of the compute source creator.</p>
             * 
             * <strong>example:</strong>
             * <p>test</p>
             */
            public Builder creatorName(String creatorName) {
                this.creatorName = creatorName;
                return this;
            }

            /**
             * <p>The description.</p>
             * 
             * <strong>example:</strong>
             * <p>compute source for xxx.</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The display name.</p>
             * 
             * <strong>example:</strong>
             * <p>dp_test</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>The creation timestamp.</p>
             * 
             * <strong>example:</strong>
             * <p>1681881607000</p>
             */
            public Builder gmtCreate(String gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The update timestamp.</p>
             * 
             * <strong>example:</strong>
             * <p>1711881607000</p>
             */
            public Builder gmtModified(String gmtModified) {
                this.gmtModified = gmtModified;
                return this;
            }

            /**
             * <p>The compute source ID.</p>
             * 
             * <strong>example:</strong>
             * <p>12356</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The name of the compute source.</p>
             * 
             * <strong>example:</strong>
             * <p>dp_test</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The ID of the compute source owner.</p>
             * 
             * <strong>example:</strong>
             * <p>101101</p>
             */
            public Builder owner(String owner) {
                this.owner = owner;
                return this;
            }

            /**
             * <p>The name of the compute source owner.</p>
             * 
             * <strong>example:</strong>
             * <p>test</p>
             */
            public Builder ownerName(String ownerName) {
                this.ownerName = ownerName;
                return this;
            }

            /**
             * <p>The type of the compute source.</p>
             * 
             * <strong>example:</strong>
             * <p>MAX_COMPUTE</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public ComputeSourceInfo build() {
                return new ComputeSourceInfo(this);
            } 

        } 

    }
}
