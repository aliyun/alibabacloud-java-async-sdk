// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ats20261111.models;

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
 * {@link SubmitSessionRunInputResponseBody} extends {@link TeaModel}
 *
 * <p>SubmitSessionRunInputResponseBody</p>
 */
public class SubmitSessionRunInputResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    @com.aliyun.core.annotation.Validation(required = true)
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String requestId;

    private SubmitSessionRunInputResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitSessionRunInputResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Data data; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(SubmitSessionRunInputResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>本次操作返回的业务数据，字段含义见下级参数。</p>
         * <p>This parameter is required.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>请求的唯一标识，可用于定位本次调用。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>072a44b4-39bf-52c5-8427-55e9e2636c18</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public SubmitSessionRunInputResponseBody build() {
            return new SubmitSessionRunInputResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link SubmitSessionRunInputResponseBody} extends {@link TeaModel}
     *
     * <p>SubmitSessionRunInputResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("InputId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String inputId;

        @com.aliyun.core.annotation.NameInMap("Ordinal")
        @com.aliyun.core.annotation.Validation(required = true, minimum = 1)
        private Long ordinal;

        @com.aliyun.core.annotation.NameInMap("RunId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String runId;

        @com.aliyun.core.annotation.NameInMap("SessionId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String sessionId;

        @com.aliyun.core.annotation.NameInMap("Status")
        @com.aliyun.core.annotation.Validation(required = true)
        private String status;

        private Data(Builder builder) {
            this.inputId = builder.inputId;
            this.ordinal = builder.ordinal;
            this.runId = builder.runId;
            this.sessionId = builder.sessionId;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return inputId
         */
        public String getInputId() {
            return this.inputId;
        }

        /**
         * @return ordinal
         */
        public Long getOrdinal() {
            return this.ordinal;
        }

        /**
         * @return runId
         */
        public String getRunId() {
            return this.runId;
        }

        /**
         * @return sessionId
         */
        public String getSessionId() {
            return this.sessionId;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String inputId; 
            private Long ordinal; 
            private String runId; 
            private String sessionId; 
            private String status; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.inputId = model.inputId;
                this.ordinal = model.ordinal;
                this.runId = model.runId;
                this.sessionId = model.sessionId;
                this.status = model.status;
            } 

            /**
             * <p>调用方提交的补充输入标识。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>3be6bfba-66b0-524a-8e02-c5a88f5b71dc</p>
             */
            public Builder inputId(String inputId) {
                this.inputId = inputId;
                return this;
            }

            /**
             * <p>该输入在目标轮内的受理顺序，从 1 开始。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder ordinal(Long ordinal) {
                this.ordinal = ordinal;
                return this;
            }

            /**
             * <p>运行 ID。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1cf936e7-dad9-5e91-97aa-b50a6c958174</p>
             */
            public Builder runId(String runId) {
                this.runId = runId;
                return this;
            }

            /**
             * <p>会话 ID。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>b2a5b118-684c-513f-80c0-5265081790a8</p>
             */
            public Builder sessionId(String sessionId) {
                this.sessionId = sessionId;
                return this;
            }

            /**
             * <p>这条补充输入的处理状态。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>accepted</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
