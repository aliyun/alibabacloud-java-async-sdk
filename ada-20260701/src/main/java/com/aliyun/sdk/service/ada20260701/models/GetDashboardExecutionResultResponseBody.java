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
 * {@link GetDashboardExecutionResultResponseBody} extends {@link TeaModel}
 *
 * <p>GetDashboardExecutionResultResponseBody</p>
 */
public class GetDashboardExecutionResultResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Columns")
    private java.util.List<Columns> columns;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Rows")
    private String rows;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Long totalCount;

    private GetDashboardExecutionResultResponseBody(Builder builder) {
        this.columns = builder.columns;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.rows = builder.rows;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetDashboardExecutionResultResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return columns
     */
    public java.util.List<Columns> getColumns() {
        return this.columns;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return rows
     */
    public String getRows() {
        return this.rows;
    }

    /**
     * @return totalCount
     */
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private java.util.List<Columns> columns; 
        private String nextToken; 
        private String requestId; 
        private String rows; 
        private Long totalCount; 

        private Builder() {
        } 

        private Builder(GetDashboardExecutionResultResponseBody model) {
            this.columns = model.columns;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.rows = model.rows;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The ordered array of column metadata for the result set, including <code>Name</code>, <code>Type</code>, and <code>Nullable</code>. The order matches the cell order in each row of <code>Rows</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;Name&quot;:&quot;dt&quot;,&quot;Type&quot;:&quot;DATE&quot;,&quot;Nullable&quot;:false},{&quot;Name&quot;:&quot;revenue&quot;,&quot;Type&quot;:&quot;DECIMAL&quot;,&quot;Nullable&quot;:false}]</p>
         */
        public Builder columns(java.util.List<Columns> columns) {
            this.columns = columns;
            return this;
        }

        /**
         * <p>The opaque pagination token for the next page. This parameter is empty or not returned when all rows have been read.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJrIjoicmVzdWx0In0.0123456789abcdef012345</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The unique identity of the request, used for Tracing Analysis and troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>0A1B2C3D-4E5F-6789-ABCD-EF0123456789</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The serialized two-dimensional JSON array string of the result rows for the current page. Each cell is a string, number, Boolean, or <code>null</code>. <code>DECIMAL</code> values are uniformly output as strings.</p>
         * 
         * <strong>example:</strong>
         * <p>[[&quot;2026-11-19&quot;,&quot;128450.5&quot;],[&quot;2026-11-20&quot;,&quot;135210.0&quot;]]</p>
         */
        public Builder rows(String rows) {
            this.rows = rows;
            return this;
        }

        /**
         * <p>The total number of rows in the result set for this query.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder totalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public GetDashboardExecutionResultResponseBody build() {
            return new GetDashboardExecutionResultResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetDashboardExecutionResultResponseBody} extends {@link TeaModel}
     *
     * <p>GetDashboardExecutionResultResponseBody</p>
     */
    public static class Columns extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Nullable")
        private Boolean nullable;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private Columns(Builder builder) {
            this.name = builder.name;
            this.nullable = builder.nullable;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Columns create() {
            return builder().build();
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return nullable
         */
        public Boolean getNullable() {
            return this.nullable;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String name; 
            private Boolean nullable; 
            private String type; 

            private Builder() {
            } 

            private Builder(Columns model) {
                this.name = model.name;
                this.nullable = model.nullable;
                this.type = model.type;
            } 

            /**
             * <p>The name of the query result column.</p>
             * 
             * <strong>example:</strong>
             * <p>revenue</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>Specifies whether the cells in this column can be <code>null</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder nullable(Boolean nullable) {
                this.nullable = nullable;
                return this;
            }

            /**
             * <p>The physical type of the column. Valid values: <code>STRING</code>, <code>INTEGER</code>, <code>DECIMAL</code>, <code>BOOLEAN</code>, <code>DATE</code>, and <code>DATETIME</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>DECIMAL</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Columns build() {
                return new Columns(this);
            } 

        } 

    }
}
