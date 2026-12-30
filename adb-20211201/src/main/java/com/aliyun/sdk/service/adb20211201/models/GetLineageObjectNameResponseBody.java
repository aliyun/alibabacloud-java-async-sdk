// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.adb20211201.models;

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
 * {@link GetLineageObjectNameResponseBody} extends {@link TeaModel}
 *
 * <p>GetLineageObjectNameResponseBody</p>
 */
public class GetLineageObjectNameResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetLineageObjectNameResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetLineageObjectNameResponseBody create() {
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

        private Builder(GetLineageObjectNameResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The canonical physical identifier and object type of the lineage object.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>1AD222E9-E606-4A42-BF6D-8A4442913CEF</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetLineageObjectNameResponseBody build() {
            return new GetLineageObjectNameResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetLineageObjectNameResponseBody} extends {@link TeaModel}
     *
     * <p>GetLineageObjectNameResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ObjectName")
        private String objectName;

        @com.aliyun.core.annotation.NameInMap("ObjectType")
        private String objectType;

        private Data(Builder builder) {
            this.objectName = builder.objectName;
            this.objectType = builder.objectType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return objectName
         */
        public String getObjectName() {
            return this.objectName;
        }

        /**
         * @return objectType
         */
        public String getObjectType() {
            return this.objectType;
        }

        public static final class Builder {
            private String objectName; 
            private String objectType; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.objectName = model.objectName;
                this.objectType = model.objectType;
            } 

            /**
             * <p>The canonical physical identifier of the lineage object, which can be used as the ObjectName parameter in the GetLineageEdges or GetLineageLogicalObject operation.</p>
             * 
             * <strong>example:</strong>
             * <p>TABLE_COLUMN.adb.123456.col_1</p>
             */
            public Builder objectName(String objectName) {
                this.objectName = objectName;
                return this;
            }

            /**
             * <p>The query granularity. A value of TABLE indicates a table or view, and a value of COLUMN indicates a column in a table or view.</p>
             * 
             * <strong>example:</strong>
             * <p>COLUMN</p>
             */
            public Builder objectType(String objectType) {
                this.objectType = objectType;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
