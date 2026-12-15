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
 * {@link ValidatePolicyRequest} extends {@link RequestModel}
 *
 * <p>ValidatePolicyRequest</p>
 */
public class ValidatePolicyRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    @com.aliyun.core.annotation.Validation(maximum = 100, minimum = 1)
    private Integer maxResults;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PolicyDocument")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 61440, minLength = 1)
    private String policyDocument;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PolicyType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String policyType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ValidatePolicyResourceType")
    private String validatePolicyResourceType;

    private ValidatePolicyRequest(Builder builder) {
        super(builder);
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.policyDocument = builder.policyDocument;
        this.policyType = builder.policyType;
        this.validatePolicyResourceType = builder.validatePolicyResourceType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ValidatePolicyRequest create() {
        return builder().build();
    }

@Override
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
     * @return policyDocument
     */
    public String getPolicyDocument() {
        return this.policyDocument;
    }

    /**
     * @return policyType
     */
    public String getPolicyType() {
        return this.policyType;
    }

    /**
     * @return validatePolicyResourceType
     */
    public String getValidatePolicyResourceType() {
        return this.validatePolicyResourceType;
    }

    public static final class Builder extends Request.Builder<ValidatePolicyRequest, Builder> {
        private Integer maxResults; 
        private String nextToken; 
        private String policyDocument; 
        private String policyType; 
        private String validatePolicyResourceType; 

        private Builder() {
            super();
        } 

        private Builder(ValidatePolicyRequest request) {
            super(request);
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.policyDocument = request.policyDocument;
            this.policyType = request.policyType;
            this.validatePolicyResourceType = request.validatePolicyResourceType;
        } 

        /**
         * <p>The maximum number of validation results to return in a single request.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putBodyParameter("MaxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token. Leave this parameter empty for the first request. For subsequent requests, use the NextToken value returned in the previous response.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJpbmRleCI6IjIifQ==</p>
         */
        public Builder nextToken(String nextToken) {
            this.putBodyParameter("NextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The content of the access policy to validate. The maximum length is 61,440 characters.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *     &quot;Version&quot;: &quot;1&quot;,
         *     &quot;Statement&quot;: [{
         *         &quot;Effect&quot;: &quot;Allow&quot;,
         *         &quot;Action&quot;: &quot;ecs:<em>&quot;,
         *         &quot;Resources&quot;: &quot;</em>&quot; 
         *     }]
         * }</p>
         */
        public Builder policyDocument(String policyDocument) {
            this.putBodyParameter("PolicyDocument", policyDocument);
            this.policyDocument = policyDocument;
            return this;
        }

        /**
         * <p>The policy type.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>IdentityBasedPolicy</p>
         */
        public Builder policyType(String policyType) {
            this.putBodyParameter("PolicyType", policyType);
            this.policyType = policyType;
            return this;
        }

        /**
         * <p>The resource type. This parameter can be specified only when PolicyType is set to ResourceBasedPolicy. This parameter is used for more precise resource policy validation.</p>
         * 
         * <strong>example:</strong>
         * <p>ACS::OSS::Bucket</p>
         */
        public Builder validatePolicyResourceType(String validatePolicyResourceType) {
            this.putBodyParameter("ValidatePolicyResourceType", validatePolicyResourceType);
            this.validatePolicyResourceType = validatePolicyResourceType;
            return this;
        }

        @Override
        public ValidatePolicyRequest build() {
            return new ValidatePolicyRequest(this);
        } 

    } 

}
