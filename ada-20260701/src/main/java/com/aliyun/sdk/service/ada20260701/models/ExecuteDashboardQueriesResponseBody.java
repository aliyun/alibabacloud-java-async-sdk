// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ada20260701.models;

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
 * {@link ExecuteDashboardQueriesResponseBody} extends {@link TeaModel}
 *
 * <p>ExecuteDashboardQueriesResponseBody</p>
 */
public class ExecuteDashboardQueriesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Executions")
    private java.util.List<Executions> executions;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ExecuteDashboardQueriesResponseBody(Builder builder) {
        this.executions = builder.executions;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ExecuteDashboardQueriesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return executions
     */
    public java.util.List<Executions> getExecutions() {
        return this.executions;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<Executions> executions; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ExecuteDashboardQueriesResponseBody model) {
            this.executions = model.executions;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of execution receipts corresponding to each target query.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;QueryId&quot;:&quot;q_revenue_daily&quot;,&quot;ExecutionId&quot;:&quot;dqe_exampleOpaqueExecutionToken01&quot;,&quot;Status&quot;:&quot;QUEUED&quot;}]</p>
         */
        public Builder executions(java.util.List<Executions> executions) {
            this.executions = executions;
            return this;
        }

        /**
         * <p>The unique identity of the request. It is used for Tracing Analysis and troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>0A1B2C3D-4E5F-6789-ABCD-EF0123456789</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ExecuteDashboardQueriesResponseBody build() {
            return new ExecuteDashboardQueriesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ExecuteDashboardQueriesResponseBody} extends {@link TeaModel}
     *
     * <p>ExecuteDashboardQueriesResponseBody</p>
     */
    public static class Executions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ExecutionId")
        private String executionId;

        @com.aliyun.core.annotation.NameInMap("QueryId")
        private String queryId;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        private Executions(Builder builder) {
            this.executionId = builder.executionId;
            this.queryId = builder.queryId;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Executions create() {
            return builder().build();
        }

        /**
         * @return executionId
         */
        public String getExecutionId() {
            return this.executionId;
        }

        /**
         * @return queryId
         */
        public String getQueryId() {
            return this.queryId;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String executionId; 
            private String queryId; 
            private String status; 

            private Builder() {
            } 

            private Builder(Executions model) {
                this.executionId = model.executionId;
                this.queryId = model.queryId;
                this.status = model.status;
            } 

            /**
             * <p>The query execution ID generated or reused for this submission. It is used to query the progress, read the results, or cancel the execution.</p>
             * 
             * <strong>example:</strong>
             * <p>dqe_exampleOpaqueExecutionToken01</p>
             */
            public Builder executionId(String executionId) {
                this.executionId = executionId;
                return this;
            }

            /**
             * <p>The target logical query ID.</p>
             * 
             * <strong>example:</strong>
             * <p>q_revenue_daily</p>
             */
            public Builder queryId(String queryId) {
                this.queryId = queryId;
                return this;
            }

            /**
             * <p>The status of the submission receipt. Valid values: <code>QUEUED</code> (queued for execution) and <code>REUSED</code> (reuses an existing successful result, no waiting required).</p>
             * 
             * <strong>example:</strong>
             * <p>QUEUED</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public Executions build() {
                return new Executions(this);
            } 

        } 

    }
}
