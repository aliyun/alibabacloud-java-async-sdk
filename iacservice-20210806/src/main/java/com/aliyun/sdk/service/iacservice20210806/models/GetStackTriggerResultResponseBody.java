// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.iacservice20210806.models;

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
 * {@link GetStackTriggerResultResponseBody} extends {@link TeaModel}
 *
 * <p>GetStackTriggerResultResponseBody</p>
 */
public class GetStackTriggerResultResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("stackResult")
    private StackResult stackResult;

    @com.aliyun.core.annotation.NameInMap("triggerId")
    private String triggerId;

    private GetStackTriggerResultResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.stackResult = builder.stackResult;
        this.triggerId = builder.triggerId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetStackTriggerResultResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return stackResult
     */
    public StackResult getStackResult() {
        return this.stackResult;
    }

    /**
     * @return triggerId
     */
    public String getTriggerId() {
        return this.triggerId;
    }

    public static final class Builder {
        private String requestId; 
        private StackResult stackResult; 
        private String triggerId; 

        private Builder() {
        } 

        private Builder(GetStackTriggerResultResponseBody model) {
            this.requestId = model.requestId;
            this.stackResult = model.stackResult;
            this.triggerId = model.triggerId;
        } 

        /**
         * <p>The unique identifier of the request, which is used for troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>B39B62C5-3A20-5AA3-8A1C-DBCFD50C9142</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The execution results of the specified stack in the current trigger operation.</p>
         */
        public Builder stackResult(StackResult stackResult) {
            this.stackResult = stackResult;
            return this;
        }

        /**
         * <p>The ID of the trigger operation. This ID is used together with the stack ID to query the execution results.</p>
         * 
         * <strong>example:</strong>
         * <p>event-as151av2iadc5f6c2k0****</p>
         */
        public Builder triggerId(String triggerId) {
            this.triggerId = triggerId;
            return this;
        }

        public GetStackTriggerResultResponseBody build() {
            return new GetStackTriggerResultResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetStackTriggerResultResponseBody} extends {@link TeaModel}
     *
     * <p>GetStackTriggerResultResponseBody</p>
     */
    public static class Deployments extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("deploymentName")
        private String deploymentName;

        @com.aliyun.core.annotation.NameInMap("jobResult")
        private String jobResult;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("url")
        private String url;

        private Deployments(Builder builder) {
            this.deploymentName = builder.deploymentName;
            this.jobResult = builder.jobResult;
            this.status = builder.status;
            this.url = builder.url;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Deployments create() {
            return builder().build();
        }

        /**
         * @return deploymentName
         */
        public String getDeploymentName() {
            return this.deploymentName;
        }

        /**
         * @return jobResult
         */
        public String getJobResult() {
            return this.jobResult;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return url
         */
        public String getUrl() {
            return this.url;
        }

        public static final class Builder {
            private String deploymentName; 
            private String jobResult; 
            private String status; 
            private String url; 

            private Builder() {
            } 

            private Builder(Deployments model) {
                this.deploymentName = model.deploymentName;
                this.jobResult = model.jobResult;
                this.status = model.status;
                this.url = model.url;
            } 

            /**
             * <p>The name of the deployment.</p>
             * 
             * <strong>example:</strong>
             * <p>production</p>
             */
            public Builder deploymentName(String deploymentName) {
                this.deploymentName = deploymentName;
                return this;
            }

            /**
             * <p>The execution results or failure cause returned by the job.</p>
             * 
             * <strong>example:</strong>
             * <p>Plan: 1 to add, 0 to change, 0 to destroy.</p>
             */
            public Builder jobResult(String jobResult) {
                this.jobResult = jobResult;
                return this;
            }

            /**
             * <p>The job status corresponding to the deployment. For example, <code>Planning</code> indicates that a plan is being generated, <code>Planned</code> indicates that the plan has been generated, and <code>Applied</code> indicates that the changes have been applied.</p>
             * 
             * <strong>example:</strong>
             * <p>Planned</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The URL used to view the execution details of the deployment.</p>
             */
            public Builder url(String url) {
                this.url = url;
                return this;
            }

            public Deployments build() {
                return new Deployments(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetStackTriggerResultResponseBody} extends {@link TeaModel}
     *
     * <p>GetStackTriggerResultResponseBody</p>
     */
    public static class StackResult extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("deployments")
        private java.util.List<Deployments> deployments;

        @com.aliyun.core.annotation.NameInMap("errorCode")
        private String errorCode;

        @com.aliyun.core.annotation.NameInMap("message")
        private String message;

        @com.aliyun.core.annotation.NameInMap("stackId")
        private String stackId;

        @com.aliyun.core.annotation.NameInMap("stackName")
        private String stackName;

        @com.aliyun.core.annotation.NameInMap("stackStatus")
        private String stackStatus;

        @com.aliyun.core.annotation.NameInMap("triggeredStatus")
        private String triggeredStatus;

        private StackResult(Builder builder) {
            this.deployments = builder.deployments;
            this.errorCode = builder.errorCode;
            this.message = builder.message;
            this.stackId = builder.stackId;
            this.stackName = builder.stackName;
            this.stackStatus = builder.stackStatus;
            this.triggeredStatus = builder.triggeredStatus;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static StackResult create() {
            return builder().build();
        }

        /**
         * @return deployments
         */
        public java.util.List<Deployments> getDeployments() {
            return this.deployments;
        }

        /**
         * @return errorCode
         */
        public String getErrorCode() {
            return this.errorCode;
        }

        /**
         * @return message
         */
        public String getMessage() {
            return this.message;
        }

        /**
         * @return stackId
         */
        public String getStackId() {
            return this.stackId;
        }

        /**
         * @return stackName
         */
        public String getStackName() {
            return this.stackName;
        }

        /**
         * @return stackStatus
         */
        public String getStackStatus() {
            return this.stackStatus;
        }

        /**
         * @return triggeredStatus
         */
        public String getTriggeredStatus() {
            return this.triggeredStatus;
        }

        public static final class Builder {
            private java.util.List<Deployments> deployments; 
            private String errorCode; 
            private String message; 
            private String stackId; 
            private String stackName; 
            private String stackStatus; 
            private String triggeredStatus; 

            private Builder() {
            } 

            private Builder(StackResult model) {
                this.deployments = model.deployments;
                this.errorCode = model.errorCode;
                this.message = model.message;
                this.stackId = model.stackId;
                this.stackName = model.stackName;
                this.stackStatus = model.stackStatus;
                this.triggeredStatus = model.triggeredStatus;
            } 

            /**
             * <p>The list of deployment details for the current stack. This list may be empty if the deployment records have not been generated.</p>
             */
            public Builder deployments(java.util.List<Deployments> deployments) {
                this.deployments = deployments;
                return this;
            }

            /**
             * <p>The error code returned when the execution of the current stack fails. For example, <code>StackDeployment.NotFound</code> may be returned if no deployment records are found.</p>
             * 
             * <strong>example:</strong>
             * <p>StackDeployment.NotFound</p>
             */
            public Builder errorCode(String errorCode) {
                this.errorCode = errorCode;
                return this;
            }

            /**
             * <p>The description of the execution results for the current stack. If the execution fails, you can troubleshoot the cause by checking the error code and deployment details.</p>
             * 
             * <strong>example:</strong>
             * <p>Stack execution failed</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            /**
             * <p>The ID of the stack. You must use the stack ID specified during the trigger operation to query the results.</p>
             * 
             * <strong>example:</strong>
             * <p>stack-as151av2iacootes2k0****</p>
             */
            public Builder stackId(String stackId) {
                this.stackId = stackId;
                return this;
            }

            /**
             * <p>The name of the stack.</p>
             * 
             * <strong>example:</strong>
             * <p>demo-stack</p>
             */
            public Builder stackName(String stackName) {
                this.stackName = stackName;
                return this;
            }

            /**
             * <p>The execution status of the current stack. For example, <code>Waiting</code> indicates that the execution is pending, <code>Deploying</code> indicates that the execution is in progress, <code>Deployed</code> indicates that the current operation is complete, and <code>Errored</code> indicates that the execution failed. <code>Deployed</code> may also be returned when a plan is complete. Check the deployment details to determine whether the resource changes have been executed.</p>
             * 
             * <strong>example:</strong>
             * <p>Deployed</p>
             */
            public Builder stackStatus(String stackStatus) {
                this.stackStatus = stackStatus;
                return this;
            }

            /**
             * <p>The overall status of the trigger event. For example, <code>Running</code> indicates that the event continues to execute, <code>Success</code> indicates success, <code>Errored</code> indicates that the event failed, and <code>Canceled</code> indicates that the event was canceled. This field may not be returned for a historical record.</p>
             * 
             * <strong>example:</strong>
             * <p>Success</p>
             */
            public Builder triggeredStatus(String triggeredStatus) {
                this.triggeredStatus = triggeredStatus;
                return this;
            }

            public StackResult build() {
                return new StackResult(this);
            } 

        } 

    }
}
