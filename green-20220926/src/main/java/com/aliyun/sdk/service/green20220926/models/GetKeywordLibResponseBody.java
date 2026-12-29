// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.green20220926.models;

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
 * {@link GetKeywordLibResponseBody} extends {@link TeaModel}
 *
 * <p>GetKeywordLibResponseBody</p>
 */
public class GetKeywordLibResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private Integer code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("Msg")
    private String msg;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private GetKeywordLibResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.msg = builder.msg;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetKeywordLibResponseBody create() {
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
     * @return msg
     */
    public String getMsg() {
        return this.msg;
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
        private String msg; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(GetKeywordLibResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.msg = model.msg;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The error code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(Integer code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The returned data.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The detailed description of the error code.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder msg(String msg) {
            this.msg = msg;
            return this;
        }

        /**
         * <p>The ID assigned by the backend to uniquely identify the request. You can use this ID to troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>AAAAAA-BBBB-CCCCC-DDDD-EEEEEEEE****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The success indicator.</p>
         * 
         * <strong>example:</strong>
         * <p>True</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public GetKeywordLibResponseBody build() {
            return new GetKeywordLibResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetKeywordLibResponseBody} extends {@link TeaModel}
     *
     * <p>GetKeywordLibResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DistanceEnabled")
        private Boolean distanceEnabled;

        @com.aliyun.core.annotation.NameInMap("DistanceValue")
        private Integer distanceValue;

        @com.aliyun.core.annotation.NameInMap("GmtModified")
        private String gmtModified;

        @com.aliyun.core.annotation.NameInMap("KeywordCount")
        private String keywordCount;

        @com.aliyun.core.annotation.NameInMap("LibId")
        private String libId;

        @com.aliyun.core.annotation.NameInMap("LibName")
        private String libName;

        @com.aliyun.core.annotation.NameInMap("MatchMode")
        private String matchMode;

        @com.aliyun.core.annotation.NameInMap("PreprocessList")
        private java.util.List<String> preprocessList;

        @com.aliyun.core.annotation.NameInMap("Uid")
        private String uid;

        private Data(Builder builder) {
            this.distanceEnabled = builder.distanceEnabled;
            this.distanceValue = builder.distanceValue;
            this.gmtModified = builder.gmtModified;
            this.keywordCount = builder.keywordCount;
            this.libId = builder.libId;
            this.libName = builder.libName;
            this.matchMode = builder.matchMode;
            this.preprocessList = builder.preprocessList;
            this.uid = builder.uid;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return distanceEnabled
         */
        public Boolean getDistanceEnabled() {
            return this.distanceEnabled;
        }

        /**
         * @return distanceValue
         */
        public Integer getDistanceValue() {
            return this.distanceValue;
        }

        /**
         * @return gmtModified
         */
        public String getGmtModified() {
            return this.gmtModified;
        }

        /**
         * @return keywordCount
         */
        public String getKeywordCount() {
            return this.keywordCount;
        }

        /**
         * @return libId
         */
        public String getLibId() {
            return this.libId;
        }

        /**
         * @return libName
         */
        public String getLibName() {
            return this.libName;
        }

        /**
         * @return matchMode
         */
        public String getMatchMode() {
            return this.matchMode;
        }

        /**
         * @return preprocessList
         */
        public java.util.List<String> getPreprocessList() {
            return this.preprocessList;
        }

        /**
         * @return uid
         */
        public String getUid() {
            return this.uid;
        }

        public static final class Builder {
            private Boolean distanceEnabled; 
            private Integer distanceValue; 
            private String gmtModified; 
            private String keywordCount; 
            private String libId; 
            private String libName; 
            private String matchMode; 
            private java.util.List<String> preprocessList; 
            private String uid; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.distanceEnabled = model.distanceEnabled;
                this.distanceValue = model.distanceValue;
                this.gmtModified = model.gmtModified;
                this.keywordCount = model.keywordCount;
                this.libId = model.libId;
                this.libName = model.libName;
                this.matchMode = model.matchMode;
                this.preprocessList = model.preprocessList;
                this.uid = model.uid;
            } 

            /**
             * <p>Indicates whether the word distance limit for combined words is enabled.</p>
             */
            public Builder distanceEnabled(Boolean distanceEnabled) {
                this.distanceEnabled = distanceEnabled;
                return this;
            }

            /**
             * <p>The word distance for combined words, which is the maximum number of characters allowed between keywords in a combined word (&amp;). Valid values: 1 to 20000. The default value is 20 when the word distance feature is enabled but not explicitly configured. The value is null when the feature is disabled.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder distanceValue(Integer distanceValue) {
                this.distanceValue = distanceValue;
                return this;
            }

            /**
             * <p>The last modification time.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-01-29 10:26:00</p>
             */
            public Builder gmtModified(String gmtModified) {
                this.gmtModified = gmtModified;
                return this;
            }

            /**
             * <p>The number of keywords.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder keywordCount(String keywordCount) {
                this.keywordCount = keywordCount;
                return this;
            }

            /**
             * <p>The ID of the keyword library.</p>
             * 
             * <strong>example:</strong>
             * <p>customxx_xxx</p>
             */
            public Builder libId(String libId) {
                this.libId = libId;
                return this;
            }

            /**
             * <p>The name of the library.</p>
             * 
             * <strong>example:</strong>
             * <p>Test keyword library</p>
             */
            public Builder libName(String libName) {
                this.libName = libName;
                return this;
            }

            /**
             * <p>The match mode. sentence indicates exact match, where a hit occurs when the text is exactly identical to the keyword. contain indicates partial match, where a hit occurs when the text contains the keyword. The default value is contain.</p>
             * 
             * <strong>example:</strong>
             * <p>contain</p>
             */
            public Builder matchMode(String matchMode) {
                this.matchMode = matchMode;
                return this;
            }

            /**
             * <p>The preprocessing list of the library. An empty array is returned if ServiceCode is not provided or no preprocessing is configured.</p>
             */
            public Builder preprocessList(java.util.List<String> preprocessList) {
                this.preprocessList = preprocessList;
                return this;
            }

            /**
             * <p>The ID of the primary account.</p>
             * 
             * <strong>example:</strong>
             * <p>1825457112123838</p>
             */
            public Builder uid(String uid) {
                this.uid = uid;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
