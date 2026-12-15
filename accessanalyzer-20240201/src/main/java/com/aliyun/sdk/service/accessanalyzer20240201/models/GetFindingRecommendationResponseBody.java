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
 * {@link GetFindingRecommendationResponseBody} extends {@link TeaModel}
 *
 * <p>GetFindingRecommendationResponseBody</p>
 */
public class GetFindingRecommendationResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("CompletedTime")
    private String completedTime;

    @com.aliyun.core.annotation.NameInMap("Error")
    private Error error;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RecommendationType")
    private String recommendationType;

    @com.aliyun.core.annotation.NameInMap("RecommendedSteps")
    private java.util.List<RecommendedSteps> recommendedSteps;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("ResourceArn")
    private String resourceArn;

    @com.aliyun.core.annotation.NameInMap("StartedTime")
    private String startedTime;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    private GetFindingRecommendationResponseBody(Builder builder) {
        this.completedTime = builder.completedTime;
        this.error = builder.error;
        this.nextToken = builder.nextToken;
        this.recommendationType = builder.recommendationType;
        this.recommendedSteps = builder.recommendedSteps;
        this.requestId = builder.requestId;
        this.resourceArn = builder.resourceArn;
        this.startedTime = builder.startedTime;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetFindingRecommendationResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return completedTime
     */
    public String getCompletedTime() {
        return this.completedTime;
    }

    /**
     * @return error
     */
    public Error getError() {
        return this.error;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return recommendationType
     */
    public String getRecommendationType() {
        return this.recommendationType;
    }

    /**
     * @return recommendedSteps
     */
    public java.util.List<RecommendedSteps> getRecommendedSteps() {
        return this.recommendedSteps;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return resourceArn
     */
    public String getResourceArn() {
        return this.resourceArn;
    }

    /**
     * @return startedTime
     */
    public String getStartedTime() {
        return this.startedTime;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    public static final class Builder {
        private String completedTime; 
        private Error error; 
        private String nextToken; 
        private String recommendationType; 
        private java.util.List<RecommendedSteps> recommendedSteps; 
        private String requestId; 
        private String resourceArn; 
        private String startedTime; 
        private String status; 

        private Builder() {
        } 

        private Builder(GetFindingRecommendationResponseBody model) {
            this.completedTime = model.completedTime;
            this.error = model.error;
            this.nextToken = model.nextToken;
            this.recommendationType = model.recommendationType;
            this.recommendedSteps = model.recommendedSteps;
            this.requestId = model.requestId;
            this.resourceArn = model.resourceArn;
            this.startedTime = model.startedTime;
            this.status = model.status;
        } 

        /**
         * <p>The time when the recommendation was completed.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-03-01T10:00:05Z16Z</p>
         */
        public Builder completedTime(String completedTime) {
            this.completedTime = completedTime;
            return this;
        }

        /**
         * <p>The error message of the recommendation fault.</p>
         */
        public Builder error(Error error) {
            this.error = error;
            return this;
        }

        /**
         * <p>The pagination token. This value is returned when more steps are available and can be used in the next request.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJpbmRleCI6IjIifQ==</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The type of the recommendation.</p>
         * 
         * <strong>example:</strong>
         * <p>OverPrivilegedRecommendation</p>
         */
        public Builder recommendationType(String recommendationType) {
            this.recommendationType = recommendationType;
            return this;
        }

        /**
         * <p>The list of recommended steps.</p>
         */
        public Builder recommendedSteps(java.util.List<RecommendedSteps> recommendedSteps) {
            this.recommendedSteps = recommendedSteps;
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

        /**
         * <p>The ARN of the resource analyzed in the finding.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::1234567890:user/testuser</p>
         */
        public Builder resourceArn(String resourceArn) {
            this.resourceArn = resourceArn;
            return this;
        }

        /**
         * <p>The time when the recommendation was generated. The time is in ISO 8601 format and in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-03-01T10:00:00Z</p>
         */
        public Builder startedTime(String startedTime) {
            this.startedTime = startedTime;
            return this;
        }

        /**
         * <p>The current status of the governance recommendation.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCEEDED</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public GetFindingRecommendationResponseBody build() {
            return new GetFindingRecommendationResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetFindingRecommendationResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingRecommendationResponseBody</p>
     */
    public static class Error extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Code")
        private String code;

        @com.aliyun.core.annotation.NameInMap("Message")
        private String message;

        private Error(Builder builder) {
            this.code = builder.code;
            this.message = builder.message;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Error create() {
            return builder().build();
        }

        /**
         * @return code
         */
        public String getCode() {
            return this.code;
        }

        /**
         * @return message
         */
        public String getMessage() {
            return this.message;
        }

        public static final class Builder {
            private String code; 
            private String message; 

            private Builder() {
            } 

            private Builder(Error model) {
                this.code = model.code;
                this.message = model.message;
            } 

            /**
             * <p>The error code.</p>
             * 
             * <strong>example:</strong>
             * <p>InternalError</p>
             */
            public Builder code(String code) {
                this.code = code;
                return this;
            }

            /**
             * <p>The error message.</p>
             * 
             * <strong>example:</strong>
             * <p>The request processing has failed due to some unknown error.</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            public Error build() {
                return new Error(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingRecommendationResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingRecommendationResponseBody</p>
     */
    public static class OverPrivilegedRecommendedStep extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("PolicyArn")
        private String policyArn;

        @com.aliyun.core.annotation.NameInMap("PolicyAttachedScopes")
        private java.util.List<String> policyAttachedScopes;

        @com.aliyun.core.annotation.NameInMap("PolicyUpdateTime")
        private String policyUpdateTime;

        @com.aliyun.core.annotation.NameInMap("RecommendedAction")
        private String recommendedAction;

        @com.aliyun.core.annotation.NameInMap("RecommendedPolicyArn")
        private String recommendedPolicyArn;

        @com.aliyun.core.annotation.NameInMap("RecommendedPolicyAttachedScopes")
        private java.util.List<String> recommendedPolicyAttachedScopes;

        private OverPrivilegedRecommendedStep(Builder builder) {
            this.policyArn = builder.policyArn;
            this.policyAttachedScopes = builder.policyAttachedScopes;
            this.policyUpdateTime = builder.policyUpdateTime;
            this.recommendedAction = builder.recommendedAction;
            this.recommendedPolicyArn = builder.recommendedPolicyArn;
            this.recommendedPolicyAttachedScopes = builder.recommendedPolicyAttachedScopes;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OverPrivilegedRecommendedStep create() {
            return builder().build();
        }

        /**
         * @return policyArn
         */
        public String getPolicyArn() {
            return this.policyArn;
        }

        /**
         * @return policyAttachedScopes
         */
        public java.util.List<String> getPolicyAttachedScopes() {
            return this.policyAttachedScopes;
        }

        /**
         * @return policyUpdateTime
         */
        public String getPolicyUpdateTime() {
            return this.policyUpdateTime;
        }

        /**
         * @return recommendedAction
         */
        public String getRecommendedAction() {
            return this.recommendedAction;
        }

        /**
         * @return recommendedPolicyArn
         */
        public String getRecommendedPolicyArn() {
            return this.recommendedPolicyArn;
        }

        /**
         * @return recommendedPolicyAttachedScopes
         */
        public java.util.List<String> getRecommendedPolicyAttachedScopes() {
            return this.recommendedPolicyAttachedScopes;
        }

        public static final class Builder {
            private String policyArn; 
            private java.util.List<String> policyAttachedScopes; 
            private String policyUpdateTime; 
            private String recommendedAction; 
            private String recommendedPolicyArn; 
            private java.util.List<String> recommendedPolicyAttachedScopes; 

            private Builder() {
            } 

            private Builder(OverPrivilegedRecommendedStep model) {
                this.policyArn = model.policyArn;
                this.policyAttachedScopes = model.policyAttachedScopes;
                this.policyUpdateTime = model.policyUpdateTime;
                this.recommendedAction = model.recommendedAction;
                this.recommendedPolicyArn = model.recommendedPolicyArn;
                this.recommendedPolicyAttachedScopes = model.recommendedPolicyAttachedScopes;
            } 

            /**
             * <p>The ARN of the currently attached policy.</p>
             * 
             * <strong>example:</strong>
             * <p>acs:ram::system:policy/AliyunOSSFullAccess</p>
             */
            public Builder policyArn(String policyArn) {
                this.policyArn = policyArn;
                return this;
            }

            /**
             * <p>The list of authorization scopes for the current policy.</p>
             */
            public Builder policyAttachedScopes(java.util.List<String> policyAttachedScopes) {
                this.policyAttachedScopes = policyAttachedScopes;
                return this;
            }

            /**
             * <p>The time when the policy was last modified. The time is in ISO 8601 format and in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2022-01-01T00:00:00Z</p>
             */
            public Builder policyUpdateTime(String policyUpdateTime) {
                this.policyUpdateTime = policyUpdateTime;
                return this;
            }

            /**
             * <p>The recommended action. Valid values: DETACH_POLICY, ATTACH_POLICY.</p>
             * 
             * <strong>example:</strong>
             * <p>DETACH_POLICY</p>
             */
            public Builder recommendedAction(String recommendedAction) {
                this.recommendedAction = recommendedAction;
                return this;
            }

            /**
             * <p>The ARN of the recommended access policy to grant.</p>
             * 
             * <strong>example:</strong>
             * <p>acs:ram::1234567890:policy/RecommendedPolicy</p>
             */
            public Builder recommendedPolicyArn(String recommendedPolicyArn) {
                this.recommendedPolicyArn = recommendedPolicyArn;
                return this;
            }

            /**
             * <p>The list of authorization scopes for the recommended new policy.</p>
             */
            public Builder recommendedPolicyAttachedScopes(java.util.List<String> recommendedPolicyAttachedScopes) {
                this.recommendedPolicyAttachedScopes = recommendedPolicyAttachedScopes;
                return this;
            }

            public OverPrivilegedRecommendedStep build() {
                return new OverPrivilegedRecommendedStep(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingRecommendationResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingRecommendationResponseBody</p>
     */
    public static class RecommendedSteps extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("OverPrivilegedRecommendedStep")
        private OverPrivilegedRecommendedStep overPrivilegedRecommendedStep;

        private RecommendedSteps(Builder builder) {
            this.overPrivilegedRecommendedStep = builder.overPrivilegedRecommendedStep;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RecommendedSteps create() {
            return builder().build();
        }

        /**
         * @return overPrivilegedRecommendedStep
         */
        public OverPrivilegedRecommendedStep getOverPrivilegedRecommendedStep() {
            return this.overPrivilegedRecommendedStep;
        }

        public static final class Builder {
            private OverPrivilegedRecommendedStep overPrivilegedRecommendedStep; 

            private Builder() {
            } 

            private Builder(RecommendedSteps model) {
                this.overPrivilegedRecommendedStep = model.overPrivilegedRecommendedStep;
            } 

            /**
             * <p>The details of the recommended step for over-privileged access.</p>
             */
            public Builder overPrivilegedRecommendedStep(OverPrivilegedRecommendedStep overPrivilegedRecommendedStep) {
                this.overPrivilegedRecommendedStep = overPrivilegedRecommendedStep;
                return this;
            }

            public RecommendedSteps build() {
                return new RecommendedSteps(this);
            } 

        } 

    }
}
