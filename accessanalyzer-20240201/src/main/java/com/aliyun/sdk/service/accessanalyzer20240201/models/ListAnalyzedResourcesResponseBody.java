// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.accessanalyzer20240201.models;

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
 * {@link ListAnalyzedResourcesResponseBody} extends {@link TeaModel}
 *
 * <p>ListAnalyzedResourcesResponseBody</p>
 */
public class ListAnalyzedResourcesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AnalyzedResources")
    private java.util.List<AnalyzedResources> analyzedResources;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ListAnalyzedResourcesResponseBody(Builder builder) {
        this.analyzedResources = builder.analyzedResources;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAnalyzedResourcesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return analyzedResources
     */
    public java.util.List<AnalyzedResources> getAnalyzedResources() {
        return this.analyzedResources;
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

    public static final class Builder {
        private java.util.List<AnalyzedResources> analyzedResources; 
        private String nextToken; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListAnalyzedResourcesResponseBody model) {
            this.analyzedResources = model.analyzedResources;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of analyzed resources.</p>
         */
        public Builder analyzedResources(java.util.List<AnalyzedResources> analyzedResources) {
            this.analyzedResources = analyzedResources;
            return this;
        }

        /**
         * <p>The pagination token.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJpbmRleCI6IjIifQ==</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>A1B2C3D4-E5F6-7890-ABCD-EF1234567890</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListAnalyzedResourcesResponseBody build() {
            return new ListAnalyzedResourcesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListAnalyzedResourcesResponseBody} extends {@link TeaModel}
     *
     * <p>ListAnalyzedResourcesResponseBody</p>
     */
    public static class AnalyzedResources extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ResourceArn")
        private String resourceArn;

        @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccount")
        private String resourceOwnerAccount;

        @com.aliyun.core.annotation.NameInMap("ResourceType")
        private String resourceType;

        private AnalyzedResources(Builder builder) {
            this.resourceArn = builder.resourceArn;
            this.resourceOwnerAccount = builder.resourceOwnerAccount;
            this.resourceType = builder.resourceType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AnalyzedResources create() {
            return builder().build();
        }

        /**
         * @return resourceArn
         */
        public String getResourceArn() {
            return this.resourceArn;
        }

        /**
         * @return resourceOwnerAccount
         */
        public String getResourceOwnerAccount() {
            return this.resourceOwnerAccount;
        }

        /**
         * @return resourceType
         */
        public String getResourceType() {
            return this.resourceType;
        }

        public static final class Builder {
            private String resourceArn; 
            private String resourceOwnerAccount; 
            private String resourceType; 

            private Builder() {
            } 

            private Builder(AnalyzedResources model) {
                this.resourceArn = model.resourceArn;
                this.resourceOwnerAccount = model.resourceOwnerAccount;
                this.resourceType = model.resourceType;
            } 

            /**
             * <p>The resource ARN.</p>
             * 
             * <strong>example:</strong>
             * <p>acs:oss:oss-cn-hangzhou:1234567890:my-bucket</p>
             */
            public Builder resourceArn(String resourceArn) {
                this.resourceArn = resourceArn;
                return this;
            }

            /**
             * <p>The ID of the account that owns the resource.</p>
             * 
             * <strong>example:</strong>
             * <p>1234567890</p>
             */
            public Builder resourceOwnerAccount(String resourceOwnerAccount) {
                this.resourceOwnerAccount = resourceOwnerAccount;
                return this;
            }

            /**
             * <p>The resource type.</p>
             * 
             * <strong>example:</strong>
             * <p>ACS::OSS::Bucket</p>
             */
            public Builder resourceType(String resourceType) {
                this.resourceType = resourceType;
                return this;
            }

            public AnalyzedResources build() {
                return new AnalyzedResources(this);
            } 

        } 

    }
}
