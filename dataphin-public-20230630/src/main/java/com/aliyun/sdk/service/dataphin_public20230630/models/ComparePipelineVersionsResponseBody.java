// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataphin_public20230630.models;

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
 * {@link ComparePipelineVersionsResponseBody} extends {@link TeaModel}
 *
 * <p>ComparePipelineVersionsResponseBody</p>
 */
public class ComparePipelineVersionsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("HttpStatusCode")
    private Integer httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private ComparePipelineVersionsResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.httpStatusCode = builder.httpStatusCode;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ComparePipelineVersionsResponseBody create() {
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
     * @return httpStatusCode
     */
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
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

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String code; 
        private Data data; 
        private Integer httpStatusCode; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(ComparePipelineVersionsResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The backend response code.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The version snapshots and comparison results.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The HTTP status code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The error message returned when the request fails.</p>
         * 
         * <strong>example:</strong>
         * <p>Invalid parameter</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>82E78D6B-AA8F-1FEF-8AA3-5C9DA2A79140</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public ComparePipelineVersionsResponseBody build() {
            return new ComparePipelineVersionsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ComparePipelineVersionsResponseBody} extends {@link TeaModel}
     *
     * <p>ComparePipelineVersionsResponseBody</p>
     */
    public static class Left extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BasicInfo")
        private String basicInfo;

        @com.aliyun.core.annotation.NameInMap("PipelineConfig")
        private String pipelineConfig;

        @com.aliyun.core.annotation.NameInMap("ScheduleConfig")
        private String scheduleConfig;

        @com.aliyun.core.annotation.NameInMap("Version")
        private Integer version;

        private Left(Builder builder) {
            this.basicInfo = builder.basicInfo;
            this.pipelineConfig = builder.pipelineConfig;
            this.scheduleConfig = builder.scheduleConfig;
            this.version = builder.version;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Left create() {
            return builder().build();
        }

        /**
         * @return basicInfo
         */
        public String getBasicInfo() {
            return this.basicInfo;
        }

        /**
         * @return pipelineConfig
         */
        public String getPipelineConfig() {
            return this.pipelineConfig;
        }

        /**
         * @return scheduleConfig
         */
        public String getScheduleConfig() {
            return this.scheduleConfig;
        }

        /**
         * @return version
         */
        public Integer getVersion() {
            return this.version;
        }

        public static final class Builder {
            private String basicInfo; 
            private String pipelineConfig; 
            private String scheduleConfig; 
            private Integer version; 

            private Builder() {
            } 

            private Builder(Left model) {
                this.basicInfo = model.basicInfo;
                this.pipelineConfig = model.pipelineConfig;
                this.scheduleConfig = model.scheduleConfig;
                this.version = model.version;
            } 

            /**
             * <p>The normalized JSON object string of the basic information. pipelineName indicates the task name, directory indicates the folder, owner indicates the owner ID, mode indicates the configuration mode, settings indicates the runtime settings object, and enableArrow indicates whether Arrow is enabled. Unset keys may be omitted.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;directory&quot;:&quot;/orders&quot;,&quot;enableArrow&quot;:false,&quot;mode&quot;:&quot;PIPELINE&quot;,&quot;owner&quot;:&quot;12345&quot;,&quot;pipelineName&quot;:&quot;orders_daily&quot;,&quot;settings&quot;:{&quot;speed&quot;:{&quot;concurrent&quot;:5}}}</p>
             */
            public Builder basicInfo(String basicInfo) {
                this.basicInfo = basicInfo;
                return this;
            }

            /**
             * <p>The normalized JSON string of the execution configuration or script. steps indicates the execution steps, and order.hops indicates the connections. Steps, connections, and exception handling relationships are sorted, while column mappings retain their original order. You can directly compare the left and right strings. Incremental updates in graph mode require reassembly according to the Steps and Hops of OAPipelineConfig.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;steps&quot;:[{&quot;name&quot;:&quot;read_orders&quot;,&quot;category&quot;:&quot;reader&quot;,&quot;stepType&quot;:&quot;mysql&quot;,&quot;parameter&quot;:{&quot;table&quot;:&quot;orders&quot;,&quot;column&quot;:[&quot;id&quot;]}},{&quot;name&quot;:&quot;write_orders&quot;,&quot;category&quot;:&quot;writer&quot;,&quot;stepType&quot;:&quot;mysql&quot;,&quot;parameter&quot;:{&quot;table&quot;:&quot;orders_copy&quot;,&quot;column&quot;:[&quot;id&quot;]}}],&quot;order&quot;:{&quot;hops&quot;:[{&quot;from&quot;:&quot;read_orders&quot;,&quot;to&quot;:&quot;write_orders&quot;}]}}</p>
             */
            public Builder pipelineConfig(String pipelineConfig) {
                this.pipelineConfig = pipelineConfig;
                return this;
            }

            /**
             * <p>The normalized JSON object string of the scheduling snapshot. Internal keys include scheduleIntervalType (cycle), cronExpression (scheduling time), and owner (owner ID). The value is {} when no scheduling configuration exists. You can directly compare the left and right strings. The snapshot may contain read-only fields. When updating, select only the keys to be modified that are supported by OAScheduleConfig.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;cronExpression&quot;:&quot;0 0 1 * * ?&quot;}</p>
             */
            public Builder scheduleConfig(String scheduleConfig) {
                this.scheduleConfig = scheduleConfig;
                return this;
            }

            /**
             * <p>The commit version number of this side. The current draft does not have a commit version number.</p>
             * 
             * <strong>example:</strong>
             * <p>7</p>
             */
            public Builder version(Integer version) {
                this.version = version;
                return this;
            }

            public Left build() {
                return new Left(this);
            } 

        } 

    }
    /**
     * 
     * {@link ComparePipelineVersionsResponseBody} extends {@link TeaModel}
     *
     * <p>ComparePipelineVersionsResponseBody</p>
     */
    public static class Right extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BasicInfo")
        private String basicInfo;

        @com.aliyun.core.annotation.NameInMap("PipelineConfig")
        private String pipelineConfig;

        @com.aliyun.core.annotation.NameInMap("ScheduleConfig")
        private String scheduleConfig;

        @com.aliyun.core.annotation.NameInMap("Version")
        private Integer version;

        private Right(Builder builder) {
            this.basicInfo = builder.basicInfo;
            this.pipelineConfig = builder.pipelineConfig;
            this.scheduleConfig = builder.scheduleConfig;
            this.version = builder.version;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Right create() {
            return builder().build();
        }

        /**
         * @return basicInfo
         */
        public String getBasicInfo() {
            return this.basicInfo;
        }

        /**
         * @return pipelineConfig
         */
        public String getPipelineConfig() {
            return this.pipelineConfig;
        }

        /**
         * @return scheduleConfig
         */
        public String getScheduleConfig() {
            return this.scheduleConfig;
        }

        /**
         * @return version
         */
        public Integer getVersion() {
            return this.version;
        }

        public static final class Builder {
            private String basicInfo; 
            private String pipelineConfig; 
            private String scheduleConfig; 
            private Integer version; 

            private Builder() {
            } 

            private Builder(Right model) {
                this.basicInfo = model.basicInfo;
                this.pipelineConfig = model.pipelineConfig;
                this.scheduleConfig = model.scheduleConfig;
                this.version = model.version;
            } 

            /**
             * <p>The normalized JSON object string of the basic information. pipelineName indicates the task name, directory indicates the folder, owner indicates the owner ID, mode indicates the configuration mode, settings indicates the runtime settings object, and enableArrow indicates whether Arrow is enabled. Unset keys may be omitted.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;directory&quot;:&quot;/orders&quot;,&quot;enableArrow&quot;:false,&quot;mode&quot;:&quot;PIPELINE&quot;,&quot;owner&quot;:&quot;12345&quot;,&quot;pipelineName&quot;:&quot;orders_daily&quot;,&quot;settings&quot;:{&quot;speed&quot;:{&quot;concurrent&quot;:5}}}</p>
             */
            public Builder basicInfo(String basicInfo) {
                this.basicInfo = basicInfo;
                return this;
            }

            /**
             * <p>The normalized JSON string of the execution configuration or script. steps indicates the execution steps, and order.hops indicates the connections. Steps, connections, and exception handling relationships are sorted, while column mappings retain their original order. You can directly compare the left and right strings. Incremental updates in graph mode require reassembly according to the Steps and Hops of OAPipelineConfig.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;steps&quot;:[{&quot;name&quot;:&quot;read_orders&quot;,&quot;category&quot;:&quot;reader&quot;,&quot;stepType&quot;:&quot;mysql&quot;,&quot;parameter&quot;:{&quot;table&quot;:&quot;orders&quot;,&quot;column&quot;:[&quot;id&quot;]}},{&quot;name&quot;:&quot;write_orders&quot;,&quot;category&quot;:&quot;writer&quot;,&quot;stepType&quot;:&quot;mysql&quot;,&quot;parameter&quot;:{&quot;table&quot;:&quot;orders_copy&quot;,&quot;column&quot;:[&quot;id&quot;]}}],&quot;order&quot;:{&quot;hops&quot;:[{&quot;from&quot;:&quot;read_orders&quot;,&quot;to&quot;:&quot;write_orders&quot;}]}}</p>
             */
            public Builder pipelineConfig(String pipelineConfig) {
                this.pipelineConfig = pipelineConfig;
                return this;
            }

            /**
             * <p>The normalized JSON object string of the scheduling snapshot. Internal keys include scheduleIntervalType (cycle), cronExpression (scheduling time), and owner (owner ID). The value is {} when no scheduling configuration exists. You can directly compare the left and right strings. The snapshot may contain read-only fields. When updating, select only the keys to be modified that are supported by OAScheduleConfig.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;cronExpression&quot;:&quot;0 0 4 * * ?&quot;}</p>
             */
            public Builder scheduleConfig(String scheduleConfig) {
                this.scheduleConfig = scheduleConfig;
                return this;
            }

            /**
             * <p>The right commit version number. If RightVersion is not specified, the latest submitted version is used for BASIC projects, and the latest published version is used for dual-environment projects.</p>
             * 
             * <strong>example:</strong>
             * <p>8</p>
             */
            public Builder version(Integer version) {
                this.version = version;
                return this;
            }

            public Right build() {
                return new Right(this);
            } 

        } 

    }
    /**
     * 
     * {@link ComparePipelineVersionsResponseBody} extends {@link TeaModel}
     *
     * <p>ComparePipelineVersionsResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BasicInfoEqual")
        private Boolean basicInfoEqual;

        @com.aliyun.core.annotation.NameInMap("Left")
        private Left left;

        @com.aliyun.core.annotation.NameInMap("PipelineConfigEqual")
        private Boolean pipelineConfigEqual;

        @com.aliyun.core.annotation.NameInMap("Right")
        private Right right;

        @com.aliyun.core.annotation.NameInMap("ScheduleConfigEqual")
        private Boolean scheduleConfigEqual;

        private Data(Builder builder) {
            this.basicInfoEqual = builder.basicInfoEqual;
            this.left = builder.left;
            this.pipelineConfigEqual = builder.pipelineConfigEqual;
            this.right = builder.right;
            this.scheduleConfigEqual = builder.scheduleConfigEqual;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return basicInfoEqual
         */
        public Boolean getBasicInfoEqual() {
            return this.basicInfoEqual;
        }

        /**
         * @return left
         */
        public Left getLeft() {
            return this.left;
        }

        /**
         * @return pipelineConfigEqual
         */
        public Boolean getPipelineConfigEqual() {
            return this.pipelineConfigEqual;
        }

        /**
         * @return right
         */
        public Right getRight() {
            return this.right;
        }

        /**
         * @return scheduleConfigEqual
         */
        public Boolean getScheduleConfigEqual() {
            return this.scheduleConfigEqual;
        }

        public static final class Builder {
            private Boolean basicInfoEqual; 
            private Left left; 
            private Boolean pipelineConfigEqual; 
            private Right right; 
            private Boolean scheduleConfigEqual; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.basicInfoEqual = model.basicInfoEqual;
                this.left = model.left;
                this.pipelineConfigEqual = model.pipelineConfigEqual;
                this.right = model.right;
                this.scheduleConfigEqual = model.scheduleConfigEqual;
            } 

            /**
             * <p>Indicates whether the basic information is consistent. A value of true indicates that the basic information is consistent. A value of false indicates that differences exist.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder basicInfoEqual(Boolean basicInfoEqual) {
                this.basicInfoEqual = basicInfoEqual;
                return this;
            }

            /**
             * <p>The left snapshot.</p>
             */
            public Builder left(Left left) {
                this.left = left;
                return this;
            }

            /**
             * <p>Indicates whether the pipeline configuration is consistent. A value of true indicates that the pipeline configuration is consistent. A value of false indicates that differences exist.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder pipelineConfigEqual(Boolean pipelineConfigEqual) {
                this.pipelineConfigEqual = pipelineConfigEqual;
                return this;
            }

            /**
             * <p>The right snapshot.</p>
             */
            public Builder right(Right right) {
                this.right = right;
                return this;
            }

            /**
             * <p>Indicates whether the scheduling configuration is consistent. A value of true indicates that the scheduling configuration is consistent. A value of false indicates that differences exist.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder scheduleConfigEqual(Boolean scheduleConfigEqual) {
                this.scheduleConfigEqual = scheduleConfigEqual;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
