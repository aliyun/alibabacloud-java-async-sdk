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
 * {@link ListIncidentProgressResponseBody} extends {@link TeaModel}
 *
 * <p>ListIncidentProgressResponseBody</p>
 */
public class ListIncidentProgressResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private Integer code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private java.util.List<Data> data;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private ListIncidentProgressResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListIncidentProgressResponseBody create() {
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
    public java.util.List<Data> getData() {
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
        private java.util.List<Data> data; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(ListIncidentProgressResponseBody model) {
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
         * <p>处理进展列表</p>
         */
        public Builder data(java.util.List<Data> data) {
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

        public ListIncidentProgressResponseBody build() {
            return new ListIncidentProgressResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListIncidentProgressResponseBody} extends {@link TeaModel}
     *
     * <p>ListIncidentProgressResponseBody</p>
     */
    public static class ProgressDesc extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("En")
        private String en;

        @com.aliyun.core.annotation.NameInMap("Zh")
        private String zh;

        private ProgressDesc(Builder builder) {
            this.en = builder.en;
            this.zh = builder.zh;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ProgressDesc create() {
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

            private Builder(ProgressDesc model) {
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

            public ProgressDesc build() {
                return new ProgressDesc(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListIncidentProgressResponseBody} extends {@link TeaModel}
     *
     * <p>ListIncidentProgressResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("GmtCreateTimeStamp")
        private Long gmtCreateTimeStamp;

        @com.aliyun.core.annotation.NameInMap("PhdVid")
        private String phdVid;

        @com.aliyun.core.annotation.NameInMap("ProgressDesc")
        private ProgressDesc progressDesc;

        private Data(Builder builder) {
            this.gmtCreateTimeStamp = builder.gmtCreateTimeStamp;
            this.phdVid = builder.phdVid;
            this.progressDesc = builder.progressDesc;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return gmtCreateTimeStamp
         */
        public Long getGmtCreateTimeStamp() {
            return this.gmtCreateTimeStamp;
        }

        /**
         * @return phdVid
         */
        public String getPhdVid() {
            return this.phdVid;
        }

        /**
         * @return progressDesc
         */
        public ProgressDesc getProgressDesc() {
            return this.progressDesc;
        }

        public static final class Builder {
            private Long gmtCreateTimeStamp; 
            private String phdVid; 
            private ProgressDesc progressDesc; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.gmtCreateTimeStamp = model.gmtCreateTimeStamp;
                this.phdVid = model.phdVid;
                this.progressDesc = model.progressDesc;
            } 

            /**
             * GmtCreateTimeStamp.
             */
            public Builder gmtCreateTimeStamp(Long gmtCreateTimeStamp) {
                this.gmtCreateTimeStamp = gmtCreateTimeStamp;
                return this;
            }

            /**
             * <p>事件单号</p>
             */
            public Builder phdVid(String phdVid) {
                this.phdVid = phdVid;
                return this;
            }

            /**
             * ProgressDesc.
             */
            public Builder progressDesc(ProgressDesc progressDesc) {
                this.progressDesc = progressDesc;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
