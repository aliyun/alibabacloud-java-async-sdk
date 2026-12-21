// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link ListIntegrationPolicyResourcesRequest} extends {@link RequestModel}
 *
 * <p>ListIntegrationPolicyResourcesRequest</p>
 */
public class ListIntegrationPolicyResourcesRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("policyId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String policyId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("kind")
    private String kind;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("labelSelectors")
    private java.util.Map<String, String> labelSelectors;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("namespace")
    private String namespace;

    private ListIntegrationPolicyResourcesRequest(Builder builder) {
        super(builder);
        this.policyId = builder.policyId;
        this.kind = builder.kind;
        this.labelSelectors = builder.labelSelectors;
        this.namespace = builder.namespace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListIntegrationPolicyResourcesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return policyId
     */
    public String getPolicyId() {
        return this.policyId;
    }

    /**
     * @return kind
     */
    public String getKind() {
        return this.kind;
    }

    /**
     * @return labelSelectors
     */
    public java.util.Map<String, String> getLabelSelectors() {
        return this.labelSelectors;
    }

    /**
     * @return namespace
     */
    public String getNamespace() {
        return this.namespace;
    }

    public static final class Builder extends Request.Builder<ListIntegrationPolicyResourcesRequest, Builder> {
        private String policyId; 
        private String kind; 
        private java.util.Map<String, String> labelSelectors; 
        private String namespace; 

        private Builder() {
            super();
        } 

        private Builder(ListIntegrationPolicyResourcesRequest request) {
            super(request);
            this.policyId = request.policyId;
            this.kind = request.kind;
            this.labelSelectors = request.labelSelectors;
            this.namespace = request.namespace;
        } 

        /**
         * <p>The ID of the access center policy.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>policy-273c360bed1948818c5fb861886bc405</p>
         */
        public Builder policyId(String policyId) {
            this.putPathParameter("policyId", policyId);
            this.policyId = policyId;
            return this;
        }

        /**
         * <p>The name of the addon release.</p>
         * 
         * <strong>example:</strong>
         * <p>Environment</p>
         */
        public Builder kind(String kind) {
            this.putQueryParameter("kind", kind);
            this.kind = kind;
            return this;
        }

        /**
         * <p>The label selector.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;app&quot;:&quot;cms-exporter&quot;}</p>
         */
        public Builder labelSelectors(java.util.Map<String, String> labelSelectors) {
            String labelSelectorsShrink = shrink(labelSelectors, "labelSelectors", "json");
            this.putQueryParameter("labelSelectors", labelSelectorsShrink);
            this.labelSelectors = labelSelectors;
            return this;
        }

        /**
         * <p>The name of the workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>plugin-test-not-delete-default</p>
         */
        public Builder namespace(String namespace) {
            this.putQueryParameter("namespace", namespace);
            this.namespace = namespace;
            return this;
        }

        @Override
        public ListIntegrationPolicyResourcesRequest build() {
            return new ListIntegrationPolicyResourcesRequest(this);
        } 

    } 

}
