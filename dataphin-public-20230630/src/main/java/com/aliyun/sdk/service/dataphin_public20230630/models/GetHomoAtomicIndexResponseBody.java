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
 * {@link GetHomoAtomicIndexResponseBody} extends {@link TeaModel}
 *
 * <p>GetHomoAtomicIndexResponseBody</p>
 */
public class GetHomoAtomicIndexResponseBody extends TeaModel {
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

    private GetHomoAtomicIndexResponseBody(Builder builder) {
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

    public static GetHomoAtomicIndexResponseBody create() {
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

        private Builder(GetHomoAtomicIndexResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The error code. A value of OK indicates that the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The query result of homologous atomic metrics.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The HTTP status code returned by the backend.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>75DD06F8-1661-5A6E-B0A6-7E23133BDC60</p>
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

        public GetHomoAtomicIndexResponseBody build() {
            return new GetHomoAtomicIndexResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetHomoAtomicIndexResponseBody} extends {@link TeaModel}
     *
     * <p>GetHomoAtomicIndexResponseBody</p>
     */
    public static class DerivedAtomicIndexGroups extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("GroupKey")
        private String groupKey;

        @com.aliyun.core.annotation.NameInMap("Ids")
        private java.util.List<Long> ids;

        private DerivedAtomicIndexGroups(Builder builder) {
            this.groupKey = builder.groupKey;
            this.ids = builder.ids;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DerivedAtomicIndexGroups create() {
            return builder().build();
        }

        /**
         * @return groupKey
         */
        public String getGroupKey() {
            return this.groupKey;
        }

        /**
         * @return ids
         */
        public java.util.List<Long> getIds() {
            return this.ids;
        }

        public static final class Builder {
            private String groupKey; 
            private java.util.List<Long> ids; 

            private Builder() {
            } 

            private Builder(DerivedAtomicIndexGroups model) {
                this.groupKey = model.groupKey;
                this.ids = model.ids;
            } 

            /**
             * <p>The name of the source table.</p>
             * 
             * <strong>example:</strong>
             * <p>fct_c21c3ac0af</p>
             */
            public Builder groupKey(String groupKey) {
                this.groupKey = groupKey;
                return this;
            }

            /**
             * <p>The list of atomic metric IDs in the current source table group. Call GetAtomicIndex for each ID to query details.</p>
             */
            public Builder ids(java.util.List<Long> ids) {
                this.ids = ids;
                return this;
            }

            public DerivedAtomicIndexGroups build() {
                return new DerivedAtomicIndexGroups(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetHomoAtomicIndexResponseBody} extends {@link TeaModel}
     *
     * <p>GetHomoAtomicIndexResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DerivedAtomicIndexGroups")
        private java.util.List<DerivedAtomicIndexGroups> derivedAtomicIndexGroups;

        private Data(Builder builder) {
            this.derivedAtomicIndexGroups = builder.derivedAtomicIndexGroups;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return derivedAtomicIndexGroups
         */
        public java.util.List<DerivedAtomicIndexGroups> getDerivedAtomicIndexGroups() {
            return this.derivedAtomicIndexGroups;
        }

        public static final class Builder {
            private java.util.List<DerivedAtomicIndexGroups> derivedAtomicIndexGroups; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.derivedAtomicIndexGroups = model.derivedAtomicIndexGroups;
            } 

            /**
             * <p>The groups of homologous atomic metrics divided by source logical tables.</p>
             */
            public Builder derivedAtomicIndexGroups(java.util.List<DerivedAtomicIndexGroups> derivedAtomicIndexGroups) {
                this.derivedAtomicIndexGroups = derivedAtomicIndexGroups;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
