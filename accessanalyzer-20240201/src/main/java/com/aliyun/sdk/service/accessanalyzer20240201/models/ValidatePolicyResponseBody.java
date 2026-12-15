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
 * {@link ValidatePolicyResponseBody} extends {@link TeaModel}
 *
 * <p>ValidatePolicyResponseBody</p>
 */
public class ValidatePolicyResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Findings")
    private java.util.List<Findings> findings;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ValidatePolicyResponseBody(Builder builder) {
        this.findings = builder.findings;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ValidatePolicyResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return findings
     */
    public java.util.List<Findings> getFindings() {
        return this.findings;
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
        private java.util.List<Findings> findings; 
        private String nextToken; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ValidatePolicyResponseBody model) {
            this.findings = model.findings;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of issues found during policy validation.</p>
         */
        public Builder findings(java.util.List<Findings> findings) {
            this.findings = findings;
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

        public ValidatePolicyResponseBody build() {
            return new ValidatePolicyResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ValidatePolicyResponseBody} extends {@link TeaModel}
     *
     * <p>ValidatePolicyResponseBody</p>
     */
    public static class Findings extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FindingType")
        private String findingType;

        @com.aliyun.core.annotation.NameInMap("IssueCode")
        private String issueCode;

        @com.aliyun.core.annotation.NameInMap("Paths")
        private java.util.List<String> paths;

        private Findings(Builder builder) {
            this.findingType = builder.findingType;
            this.issueCode = builder.issueCode;
            this.paths = builder.paths;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Findings create() {
            return builder().build();
        }

        /**
         * @return findingType
         */
        public String getFindingType() {
            return this.findingType;
        }

        /**
         * @return issueCode
         */
        public String getIssueCode() {
            return this.issueCode;
        }

        /**
         * @return paths
         */
        public java.util.List<String> getPaths() {
            return this.paths;
        }

        public static final class Builder {
            private String findingType; 
            private String issueCode; 
            private java.util.List<String> paths; 

            private Builder() {
            } 

            private Builder(Findings model) {
                this.findingType = model.findingType;
                this.issueCode = model.issueCode;
                this.paths = model.paths;
            } 

            /**
             * <p>The type of the analysis result.</p>
             * 
             * <strong>example:</strong>
             * <p>Error</p>
             */
            public Builder findingType(String findingType) {
                this.findingType = findingType;
                return this;
            }

            /**
             * <p>The unique code of the issue that identifies the specific validation rule.</p>
             * 
             * <strong>example:</strong>
             * <p>INVALID_EFFECT</p>
             */
            public Builder issueCode(String issueCode) {
                this.issueCode = issueCode;
                return this;
            }

            /**
             * <p>The list of path locations of the issue in the policy document.</p>
             */
            public Builder paths(java.util.List<String> paths) {
                this.paths = paths;
                return this;
            }

            public Findings build() {
                return new Findings(this);
            } 

        } 

    }
}
