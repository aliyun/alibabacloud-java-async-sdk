// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sysom20231230.models;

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
 * {@link GetServiceFuncStatusResponseBody} extends {@link TeaModel}
 *
 * <p>GetServiceFuncStatusResponseBody</p>
 */
public class GetServiceFuncStatusResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private GetServiceFuncStatusResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetServiceFuncStatusResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private String code; 
        private Data data; 
        private String message; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetServiceFuncStatusResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The status code.</p>
         * <ul>
         * <li>If <code>code == Success</code>, the authorization succeeded.</li>
         * <li>Other status codes indicate that the authorization failed. If the authorization failed, check the <code>message</code> field for the detailed fault information.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Success</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The returned result.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error message.</p>
         * <ul>
         * <li>If <code>code == Success</code>, this field is empty.</li>
         * <li>Otherwise, this field contains the request error message.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>result: code=1 msg=(Request failed, status_code != 200)</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>2D693121-C925-5154-8DF6-C09A8B369822</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetServiceFuncStatusResponseBody build() {
            return new GetServiceFuncStatusResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetServiceFuncStatusResponseBody} extends {@link TeaModel}
     *
     * <p>GetServiceFuncStatusResponseBody</p>
     */
    public static class Args extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("add_cmd")
        private String addCmd;

        @com.aliyun.core.annotation.NameInMap("cpu")
        private String cpu;

        @com.aliyun.core.annotation.NameInMap("java_store_path")
        private String javaStorePath;

        @com.aliyun.core.annotation.NameInMap("locks")
        private String locks;

        @com.aliyun.core.annotation.NameInMap("loop")
        private Integer loop;

        @com.aliyun.core.annotation.NameInMap("mem")
        private String mem;

        @com.aliyun.core.annotation.NameInMap("system_profiling")
        private String systemProfiling;

        private Args(Builder builder) {
            this.addCmd = builder.addCmd;
            this.cpu = builder.cpu;
            this.javaStorePath = builder.javaStorePath;
            this.locks = builder.locks;
            this.loop = builder.loop;
            this.mem = builder.mem;
            this.systemProfiling = builder.systemProfiling;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Args create() {
            return builder().build();
        }

        /**
         * @return addCmd
         */
        public String getAddCmd() {
            return this.addCmd;
        }

        /**
         * @return cpu
         */
        public String getCpu() {
            return this.cpu;
        }

        /**
         * @return javaStorePath
         */
        public String getJavaStorePath() {
            return this.javaStorePath;
        }

        /**
         * @return locks
         */
        public String getLocks() {
            return this.locks;
        }

        /**
         * @return loop
         */
        public Integer getLoop() {
            return this.loop;
        }

        /**
         * @return mem
         */
        public String getMem() {
            return this.mem;
        }

        /**
         * @return systemProfiling
         */
        public String getSystemProfiling() {
            return this.systemProfiling;
        }

        public static final class Builder {
            private String addCmd; 
            private String cpu; 
            private String javaStorePath; 
            private String locks; 
            private Integer loop; 
            private String mem; 
            private String systemProfiling; 

            private Builder() {
            } 

            private Builder(Args model) {
                this.addCmd = model.addCmd;
                this.cpu = model.cpu;
                this.javaStorePath = model.javaStorePath;
                this.locks = model.locks;
                this.loop = model.loop;
                this.mem = model.mem;
                this.systemProfiling = model.systemProfiling;
            } 

            /**
             * <p>The configuration process.</p>
             * 
             * <strong>example:</strong>
             * <p>java</p>
             */
            public Builder addCmd(String addCmd) {
                this.addCmd = addCmd;
                return this;
            }

            /**
             * <p>The on-CPU tracing switch.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder cpu(String cpu) {
                this.cpu = cpu;
                return this;
            }

            /**
             * <p>The storage path.</p>
             * 
             * <strong>example:</strong>
             * <p>/tmp/sysom/java-profiler</p>
             */
            public Builder javaStorePath(String javaStorePath) {
                this.javaStorePath = javaStorePath;
                return this;
            }

            /**
             * <p>The lock tracing switch.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder locks(String locks) {
                this.locks = locks;
                return this;
            }

            /**
             * <p>The tracing cycle.</p>
             * 
             * <strong>example:</strong>
             * <p>-1</p>
             */
            public Builder loop(Integer loop) {
                this.loop = loop;
                return this;
            }

            /**
             * <p>The memory tracing switch.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder mem(String mem) {
                this.mem = mem;
                return this;
            }

            /**
             * <p>The system profiling switch.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder systemProfiling(String systemProfiling) {
                this.systemProfiling = systemProfiling;
                return this;
            }

            public Args build() {
                return new Args(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetServiceFuncStatusResponseBody} extends {@link TeaModel}
     *
     * <p>GetServiceFuncStatusResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("args")
        private Args args;

        private Data(Builder builder) {
            this.args = builder.args;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return args
         */
        public Args getArgs() {
            return this.args;
        }

        public static final class Builder {
            private Args args; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.args = model.args;
            } 

            /**
             * <p>The configuration parameters.</p>
             */
            public Builder args(Args args) {
                this.args = args;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
