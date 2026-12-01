// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.rdsai20250507.models;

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
 * {@link DescribeSandboxTemplatesResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeSandboxTemplatesResponseBody</p>
 */
public class DescribeSandboxTemplatesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Long pageNumber;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Long pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SandboxTemplates")
    private java.util.List<SandboxTemplates> sandboxTemplates;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Long totalCount;

    private DescribeSandboxTemplatesResponseBody(Builder builder) {
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.sandboxTemplates = builder.sandboxTemplates;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSandboxTemplatesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return pageNumber
     */
    public Long getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Long getPageSize() {
        return this.pageSize;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return sandboxTemplates
     */
    public java.util.List<SandboxTemplates> getSandboxTemplates() {
        return this.sandboxTemplates;
    }

    /**
     * @return totalCount
     */
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private Integer maxResults; 
        private String nextToken; 
        private Long pageNumber; 
        private Long pageSize; 
        private String requestId; 
        private java.util.List<SandboxTemplates> sandboxTemplates; 
        private Long totalCount; 

        private Builder() {
        } 

        private Builder(DescribeSandboxTemplatesResponseBody model) {
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.pageNumber = model.pageNumber;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.sandboxTemplates = model.sandboxTemplates;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The backup parameter. You can ignore this parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>None</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The position from which the current read starts. An empty value indicates that the read starts from the beginning.</p>
         * 
         * <strong>example:</strong>
         * <p>AAAAAc3HCuYhJi/wvpk4xOr0VLYz/NvD85HpgBeRBCusEIeVQ0dHZH9jr+NP3X9Jx0iSoql55b9nd4PIDm252/a0f+U=</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Long pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>FE9C65D7-930F-57A5-A207-8C396329****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The list of sandbox templates.</p>
         */
        public Builder sandboxTemplates(java.util.List<SandboxTemplates> sandboxTemplates) {
            this.sandboxTemplates = sandboxTemplates;
            return this;
        }

        /**
         * <p>The total count of data under the current request conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder totalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public DescribeSandboxTemplatesResponseBody build() {
            return new DescribeSandboxTemplatesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeSandboxTemplatesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSandboxTemplatesResponseBody</p>
     */
    public static class SandboxTemplates extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreatedBy")
        private String createdBy;

        @com.aliyun.core.annotation.NameInMap("DefaultCpu")
        private String defaultCpu;

        @com.aliyun.core.annotation.NameInMap("DefaultDisk")
        private String defaultDisk;

        @com.aliyun.core.annotation.NameInMap("DefaultMemory")
        private String defaultMemory;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("EnableVpcAccess")
        private String enableVpcAccess;

        @com.aliyun.core.annotation.NameInMap("Image")
        private String image;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Replicas")
        private Long replicas;

        @com.aliyun.core.annotation.NameInMap("Tags")
        private java.util.Map<String, String> tags;

        @com.aliyun.core.annotation.NameInMap("TemplateId")
        private String templateId;

        private SandboxTemplates(Builder builder) {
            this.createdBy = builder.createdBy;
            this.defaultCpu = builder.defaultCpu;
            this.defaultDisk = builder.defaultDisk;
            this.defaultMemory = builder.defaultMemory;
            this.description = builder.description;
            this.enableVpcAccess = builder.enableVpcAccess;
            this.image = builder.image;
            this.name = builder.name;
            this.replicas = builder.replicas;
            this.tags = builder.tags;
            this.templateId = builder.templateId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SandboxTemplates create() {
            return builder().build();
        }

        /**
         * @return createdBy
         */
        public String getCreatedBy() {
            return this.createdBy;
        }

        /**
         * @return defaultCpu
         */
        public String getDefaultCpu() {
            return this.defaultCpu;
        }

        /**
         * @return defaultDisk
         */
        public String getDefaultDisk() {
            return this.defaultDisk;
        }

        /**
         * @return defaultMemory
         */
        public String getDefaultMemory() {
            return this.defaultMemory;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return enableVpcAccess
         */
        public String getEnableVpcAccess() {
            return this.enableVpcAccess;
        }

        /**
         * @return image
         */
        public String getImage() {
            return this.image;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return replicas
         */
        public Long getReplicas() {
            return this.replicas;
        }

        /**
         * @return tags
         */
        public java.util.Map<String, String> getTags() {
            return this.tags;
        }

        /**
         * @return templateId
         */
        public String getTemplateId() {
            return this.templateId;
        }

        public static final class Builder {
            private String createdBy; 
            private String defaultCpu; 
            private String defaultDisk; 
            private String defaultMemory; 
            private String description; 
            private String enableVpcAccess; 
            private String image; 
            private String name; 
            private Long replicas; 
            private java.util.Map<String, String> tags; 
            private String templateId; 

            private Builder() {
            } 

            private Builder(SandboxTemplates model) {
                this.createdBy = model.createdBy;
                this.defaultCpu = model.defaultCpu;
                this.defaultDisk = model.defaultDisk;
                this.defaultMemory = model.defaultMemory;
                this.description = model.description;
                this.enableVpcAccess = model.enableVpcAccess;
                this.image = model.image;
                this.name = model.name;
                this.replicas = model.replicas;
                this.tags = model.tags;
                this.templateId = model.templateId;
            } 

            /**
             * <p>The creation source of the sandbox template. Valid values:</p>
             * <ul>
             * <li>user: Created by a user.</li>
             * <li>system: Created by the system.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>user</p>
             */
            public Builder createdBy(String createdBy) {
                this.createdBy = createdBy;
                return this;
            }

            /**
             * <p>The number of CPUs for the sandbox created by using this template.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder defaultCpu(String defaultCpu) {
                this.defaultCpu = defaultCpu;
                return this;
            }

            /**
             * <p>The default disk space size of the sandbox created by using this template.</p>
             * 
             * <strong>example:</strong>
             * <p>30Gi</p>
             */
            public Builder defaultDisk(String defaultDisk) {
                this.defaultDisk = defaultDisk;
                return this;
            }

            /**
             * <p>The memory size of the sandbox created by using this template.</p>
             * 
             * <strong>example:</strong>
             * <p>4Gi</p>
             */
            public Builder defaultMemory(String defaultMemory) {
                this.defaultMemory = defaultMemory;
                return this;
            }

            /**
             * <p>The description of the sandbox template.</p>
             * 
             * <strong>example:</strong>
             * <p>code-interpreter-vpc</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>Specifies whether the sandbox created by using this template can access resources in the VPC where Supabase resides.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enableVpcAccess(String enableVpcAccess) {
                this.enableVpcAccess = enableVpcAccess;
                return this;
            }

            /**
             * <p>The container image used by the sandbox template.</p>
             * 
             * <strong>example:</strong>
             * <p>registry.example.com/example/sandbox:1.0</p>
             */
            public Builder image(String image) {
                this.image = image;
                return this;
            }

            /**
             * <p>The name of the sandbox template.</p>
             * 
             * <strong>example:</strong>
             * <p>code-interpreter</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The number of replicas for the sandbox template.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder replicas(Long replicas) {
                this.replicas = replicas;
                return this;
            }

            /**
             * <p>The custom tags of the sandbox template. The key is the tag name, and the value is the tag value.</p>
             */
            public Builder tags(java.util.Map<String, String> tags) {
                this.tags = tags;
                return this;
            }

            /**
             * <p>The ID of the sandbox template. Specify this ID when you use the template to create a sandbox.</p>
             * 
             * <strong>example:</strong>
             * <p>code-interpreter-asdxxxx</p>
             */
            public Builder templateId(String templateId) {
                this.templateId = templateId;
                return this;
            }

            public SandboxTemplates build() {
                return new SandboxTemplates(this);
            } 

        } 

    }
}
