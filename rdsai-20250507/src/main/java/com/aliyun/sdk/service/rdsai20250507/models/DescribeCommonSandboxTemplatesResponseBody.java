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
 * {@link DescribeCommonSandboxTemplatesResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeCommonSandboxTemplatesResponseBody</p>
 */
public class DescribeCommonSandboxTemplatesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Templates")
    private java.util.List<Templates> templates;

    private DescribeCommonSandboxTemplatesResponseBody(Builder builder) {
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.templates = builder.templates;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeCommonSandboxTemplatesResponseBody create() {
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
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return templates
     */
    public java.util.List<Templates> getTemplates() {
        return this.templates;
    }

    public static final class Builder {
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 
        private java.util.List<Templates> templates; 

        private Builder() {
        } 

        private Builder(DescribeCommonSandboxTemplatesResponseBody model) {
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.templates = model.templates;
        } 

        /**
         * <p>A reserved parameter. You can ignore this parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>None</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The token that specifies the starting position for the query. If you leave this parameter empty, the query starts from the beginning.</p>
         * 
         * <strong>example:</strong>
         * <p>AAAAAc3HCuYhJi/wvpk4xOr0VLYz/NvD85HpgBeRBCusEIeVQ0dHZH9jr+NP3X9Jx0iSoql55b9nd4PIDm252/a0f+U=</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>FE9C65D7-930F-57A5-A207-8C396329241C</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The sandbox templates.</p>
         */
        public Builder templates(java.util.List<Templates> templates) {
            this.templates = templates;
            return this;
        }

        public DescribeCommonSandboxTemplatesResponseBody build() {
            return new DescribeCommonSandboxTemplatesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeCommonSandboxTemplatesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeCommonSandboxTemplatesResponseBody</p>
     */
    public static class Templates extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DefaultCpu")
        private String defaultCpu;

        @com.aliyun.core.annotation.NameInMap("DefaultDisk")
        private String defaultDisk;

        @com.aliyun.core.annotation.NameInMap("DefaultMemory")
        private String defaultMemory;

        @com.aliyun.core.annotation.NameInMap("DefaultReplicas")
        private Long defaultReplicas;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        private Templates(Builder builder) {
            this.defaultCpu = builder.defaultCpu;
            this.defaultDisk = builder.defaultDisk;
            this.defaultMemory = builder.defaultMemory;
            this.defaultReplicas = builder.defaultReplicas;
            this.description = builder.description;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Templates create() {
            return builder().build();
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
         * @return defaultReplicas
         */
        public Long getDefaultReplicas() {
            return this.defaultReplicas;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private String defaultCpu; 
            private String defaultDisk; 
            private String defaultMemory; 
            private Long defaultReplicas; 
            private String description; 
            private String name; 

            private Builder() {
            } 

            private Builder(Templates model) {
                this.defaultCpu = model.defaultCpu;
                this.defaultDisk = model.defaultDisk;
                this.defaultMemory = model.defaultMemory;
                this.defaultReplicas = model.defaultReplicas;
                this.description = model.description;
                this.name = model.name;
            } 

            /**
             * <p>The default number of CPUs for sandboxes created by using this template.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder defaultCpu(String defaultCpu) {
                this.defaultCpu = defaultCpu;
                return this;
            }

            /**
             * <p>The default disk space for sandboxes created by using this template.</p>
             * 
             * <strong>example:</strong>
             * <p>30Gi</p>
             */
            public Builder defaultDisk(String defaultDisk) {
                this.defaultDisk = defaultDisk;
                return this;
            }

            /**
             * <p>The default memory size for sandboxes created by using this template, in Gi.</p>
             * 
             * <strong>example:</strong>
             * <p>1Gi</p>
             */
            public Builder defaultMemory(String defaultMemory) {
                this.defaultMemory = defaultMemory;
                return this;
            }

            /**
             * <p>The default number of pre-warmed sandboxes.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder defaultReplicas(Long defaultReplicas) {
                this.defaultReplicas = defaultReplicas;
                return this;
            }

            /**
             * <p>The description of the sandbox template.</p>
             * 
             * <strong>example:</strong>
             * <p>Execute user-provided Python code in the sandbox environment. Runs any Python script the user provides and returns the output.</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The name of the sandbox template.</p>
             * 
             * <strong>example:</strong>
             * <p>desktop</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public Templates build() {
                return new Templates(this);
            } 

        } 

    }
}
