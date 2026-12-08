// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.bdrc20230808.models;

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
 * {@link UpdateProtectionPolicyRequest} extends {@link RequestModel}
 *
 * <p>UpdateProtectionPolicyRequest</p>
 */
public class UpdateProtectionPolicyRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("ProtectionPolicyId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String protectionPolicyId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("BoundResourceCategoryIds")
    private java.util.List<String> boundResourceCategoryIds;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ProtectionPolicyName")
    private String protectionPolicyName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SubProtectionPolicies")
    private java.util.List<SubProtectionPolicies> subProtectionPolicies;

    private UpdateProtectionPolicyRequest(Builder builder) {
        super(builder);
        this.protectionPolicyId = builder.protectionPolicyId;
        this.boundResourceCategoryIds = builder.boundResourceCategoryIds;
        this.clientToken = builder.clientToken;
        this.protectionPolicyName = builder.protectionPolicyName;
        this.subProtectionPolicies = builder.subProtectionPolicies;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateProtectionPolicyRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return protectionPolicyId
     */
    public String getProtectionPolicyId() {
        return this.protectionPolicyId;
    }

    /**
     * @return boundResourceCategoryIds
     */
    public java.util.List<String> getBoundResourceCategoryIds() {
        return this.boundResourceCategoryIds;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return protectionPolicyName
     */
    public String getProtectionPolicyName() {
        return this.protectionPolicyName;
    }

    /**
     * @return subProtectionPolicies
     */
    public java.util.List<SubProtectionPolicies> getSubProtectionPolicies() {
        return this.subProtectionPolicies;
    }

    public static final class Builder extends Request.Builder<UpdateProtectionPolicyRequest, Builder> {
        private String protectionPolicyId; 
        private java.util.List<String> boundResourceCategoryIds; 
        private String clientToken; 
        private String protectionPolicyName; 
        private java.util.List<SubProtectionPolicies> subProtectionPolicies; 

        private Builder() {
            super();
        } 

        private Builder(UpdateProtectionPolicyRequest request) {
            super(request);
            this.protectionPolicyId = request.protectionPolicyId;
            this.boundResourceCategoryIds = request.boundResourceCategoryIds;
            this.clientToken = request.clientToken;
            this.protectionPolicyName = request.protectionPolicyName;
            this.subProtectionPolicies = request.subProtectionPolicies;
        } 

        /**
         * <p>The ID of the protection policy.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>p-123***7890</p>
         */
        public Builder protectionPolicyId(String protectionPolicyId) {
            this.putPathParameter("ProtectionPolicyId", protectionPolicyId);
            this.protectionPolicyId = protectionPolicyId;
            return this;
        }

        /**
         * <p>The IDs of the associated resource categories.</p>
         */
        public Builder boundResourceCategoryIds(java.util.List<String> boundResourceCategoryIds) {
            String boundResourceCategoryIdsShrink = shrink(boundResourceCategoryIds, "BoundResourceCategoryIds", "json");
            this.putBodyParameter("BoundResourceCategoryIds", boundResourceCategoryIdsShrink);
            this.boundResourceCategoryIds = boundResourceCategoryIds;
            return this;
        }

        /**
         * <p>The client token that is used to ensure the idempotence of the request. You can generate the value from your client and ensure that the value is unique across different requests. The client token can contain only ASCII characters. Note: If you do not specify this parameter, the system automatically uses the RequestId of the API request as the client token. The RequestId of each API request may be different.</p>
         * 
         * <strong>example:</strong>
         * <p>a1b2c3d4-<strong><strong>-</strong></strong>-****-a1b2c3d4f5e6</p>
         */
        public Builder clientToken(String clientToken) {
            this.putBodyParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The name of the protection policy.</p>
         * 
         * <strong>example:</strong>
         * <p>My***Policy</p>
         */
        public Builder protectionPolicyName(String protectionPolicyName) {
            this.putBodyParameter("ProtectionPolicyName", protectionPolicyName);
            this.protectionPolicyName = protectionPolicyName;
            return this;
        }

        /**
         * <p>The enabled sub-protection policies.</p>
         */
        public Builder subProtectionPolicies(java.util.List<SubProtectionPolicies> subProtectionPolicies) {
            String subProtectionPoliciesShrink = shrink(subProtectionPolicies, "SubProtectionPolicies", "json");
            this.putBodyParameter("SubProtectionPolicies", subProtectionPoliciesShrink);
            this.subProtectionPolicies = subProtectionPolicies;
            return this;
        }

        @Override
        public UpdateProtectionPolicyRequest build() {
            return new UpdateProtectionPolicyRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateProtectionPolicyRequest} extends {@link TeaModel}
     *
     * <p>UpdateProtectionPolicyRequest</p>
     */
    public static class SubProtectionPolicies extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Config")
        private String config;

        @com.aliyun.core.annotation.NameInMap("SubProtectionPolicyType")
        private String subProtectionPolicyType;

        private SubProtectionPolicies(Builder builder) {
            this.config = builder.config;
            this.subProtectionPolicyType = builder.subProtectionPolicyType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SubProtectionPolicies create() {
            return builder().build();
        }

        /**
         * @return config
         */
        public String getConfig() {
            return this.config;
        }

        /**
         * @return subProtectionPolicyType
         */
        public String getSubProtectionPolicyType() {
            return this.subProtectionPolicyType;
        }

        public static final class Builder {
            private String config; 
            private String subProtectionPolicyType; 

            private Builder() {
            } 

            private Builder(SubProtectionPolicies model) {
                this.config = model.config;
                this.subProtectionPolicyType = model.subProtectionPolicyType;
            } 

            /**
             * <p>The configuration of the sub-protection policy.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;autoSnapshotPolicyId&quot;:&quot;sp-123***7890&quot;}</p>
             */
            public Builder config(String config) {
                this.config = config;
                return this;
            }

            /**
             * <p>The type of the sub-protection policy.</p>
             * 
             * <strong>example:</strong>
             * <p>ECS_AUTO_SNAPSHOT_POLICY</p>
             */
            public Builder subProtectionPolicyType(String subProtectionPolicyType) {
                this.subProtectionPolicyType = subProtectionPolicyType;
                return this;
            }

            public SubProtectionPolicies build() {
                return new SubProtectionPolicies(this);
            } 

        } 

    }
}
