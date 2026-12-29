// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.health20261215.models;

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
 * {@link GetIncidentResponseBody} extends {@link TeaModel}
 *
 * <p>GetIncidentResponseBody</p>
 */
public class GetIncidentResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private Integer code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private GetIncidentResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetIncidentResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public Integer getCode() {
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

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private Integer code; 
        private Data data; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(GetIncidentResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * Code.
         */
        public Builder code(Integer code) {
            this.code = code;
            return this;
        }

        /**
         * <p>事件基础信息</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * Message.
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * RequestId.
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * Success.
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public GetIncidentResponseBody build() {
            return new GetIncidentResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetIncidentResponseBody} extends {@link TeaModel}
     *
     * <p>GetIncidentResponseBody</p>
     */
    public static class Title extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("En")
        private String en;

        @com.aliyun.core.annotation.NameInMap("Zh")
        private String zh;

        private Title(Builder builder) {
            this.en = builder.en;
            this.zh = builder.zh;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Title create() {
            return builder().build();
        }

        /**
         * @return en
         */
        public String getEn() {
            return this.en;
        }

        /**
         * @return zh
         */
        public String getZh() {
            return this.zh;
        }

        public static final class Builder {
            private String en; 
            private String zh; 

            private Builder() {
            } 

            private Builder(Title model) {
                this.en = model.en;
                this.zh = model.zh;
            } 

            /**
             * En.
             */
            public Builder en(String en) {
                this.en = en;
                return this;
            }

            /**
             * Zh.
             */
            public Builder zh(String zh) {
                this.zh = zh;
                return this;
            }

            public Title build() {
                return new Title(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetIncidentResponseBody} extends {@link TeaModel}
     *
     * <p>GetIncidentResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EndTimeStamp")
        private Long endTimeStamp;

        @com.aliyun.core.annotation.NameInMap("LastUpdateTimeStamp")
        private Long lastUpdateTimeStamp;

        @com.aliyun.core.annotation.NameInMap("PhdType")
        private String phdType;

        @com.aliyun.core.annotation.NameInMap("StartTimeStamp")
        private Long startTimeStamp;

        @com.aliyun.core.annotation.NameInMap("Status")
        private Integer status;

        @com.aliyun.core.annotation.NameInMap("Title")
        private Title title;

        @com.aliyun.core.annotation.NameInMap("Vid")
        private String vid;

        private Data(Builder builder) {
            this.endTimeStamp = builder.endTimeStamp;
            this.lastUpdateTimeStamp = builder.lastUpdateTimeStamp;
            this.phdType = builder.phdType;
            this.startTimeStamp = builder.startTimeStamp;
            this.status = builder.status;
            this.title = builder.title;
            this.vid = builder.vid;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return endTimeStamp
         */
        public Long getEndTimeStamp() {
            return this.endTimeStamp;
        }

        /**
         * @return lastUpdateTimeStamp
         */
        public Long getLastUpdateTimeStamp() {
            return this.lastUpdateTimeStamp;
        }

        /**
         * @return phdType
         */
        public String getPhdType() {
            return this.phdType;
        }

        /**
         * @return startTimeStamp
         */
        public Long getStartTimeStamp() {
            return this.startTimeStamp;
        }

        /**
         * @return status
         */
        public Integer getStatus() {
            return this.status;
        }

        /**
         * @return title
         */
        public Title getTitle() {
            return this.title;
        }

        /**
         * @return vid
         */
        public String getVid() {
            return this.vid;
        }

        public static final class Builder {
            private Long endTimeStamp; 
            private Long lastUpdateTimeStamp; 
            private String phdType; 
            private Long startTimeStamp; 
            private Integer status; 
            private Title title; 
            private String vid; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.endTimeStamp = model.endTimeStamp;
                this.lastUpdateTimeStamp = model.lastUpdateTimeStamp;
                this.phdType = model.phdType;
                this.startTimeStamp = model.startTimeStamp;
                this.status = model.status;
                this.title = model.title;
                this.vid = model.vid;
            } 

            /**
             * EndTimeStamp.
             */
            public Builder endTimeStamp(Long endTimeStamp) {
                this.endTimeStamp = endTimeStamp;
                return this;
            }

            /**
             * LastUpdateTimeStamp.
             */
            public Builder lastUpdateTimeStamp(Long lastUpdateTimeStamp) {
                this.lastUpdateTimeStamp = lastUpdateTimeStamp;
                return this;
            }

            /**
             * <p>事件类型，service_failure为服务异常</p>
             */
            public Builder phdType(String phdType) {
                this.phdType = phdType;
                return this;
            }

            /**
             * StartTimeStamp.
             */
            public Builder startTimeStamp(Long startTimeStamp) {
                this.startTimeStamp = startTimeStamp;
                return this;
            }

            /**
             * <p>状态，1处理中，2已完成</p>
             */
            public Builder status(Integer status) {
                this.status = status;
                return this;
            }

            /**
             * Title.
             */
            public Builder title(Title title) {
                this.title = title;
                return this;
            }

            /**
             * <p>事件单号</p>
             */
            public Builder vid(String vid) {
                this.vid = vid;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
