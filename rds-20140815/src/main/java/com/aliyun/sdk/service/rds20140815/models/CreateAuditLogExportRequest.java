// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.rds20140815.models;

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
 * {@link CreateAuditLogExportRequest} extends {@link RequestModel}
 *
 * <p>CreateAuditLogExportRequest</p>
 */
public class CreateAuditLogExportRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 128)
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DBInstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String DBInstanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndTime")
    @com.aliyun.core.annotation.Validation(required = true)
    private String endTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ExportFormat")
    private String exportFormat;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Fields")
    private java.util.List<String> fields;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Filter")
    private Filter filter;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OrderBy")
    private java.util.List<OrderBy> orderBy;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StartTime")
    @com.aliyun.core.annotation.Validation(required = true)
    private String startTime;

    private CreateAuditLogExportRequest(Builder builder) {
        super(builder);
        this.clientToken = builder.clientToken;
        this.DBInstanceId = builder.DBInstanceId;
        this.endTime = builder.endTime;
        this.exportFormat = builder.exportFormat;
        this.fields = builder.fields;
        this.filter = builder.filter;
        this.orderBy = builder.orderBy;
        this.regionId = builder.regionId;
        this.startTime = builder.startTime;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateAuditLogExportRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return DBInstanceId
     */
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    /**
     * @return endTime
     */
    public String getEndTime() {
        return this.endTime;
    }

    /**
     * @return exportFormat
     */
    public String getExportFormat() {
        return this.exportFormat;
    }

    /**
     * @return fields
     */
    public java.util.List<String> getFields() {
        return this.fields;
    }

    /**
     * @return filter
     */
    public Filter getFilter() {
        return this.filter;
    }

    /**
     * @return orderBy
     */
    public java.util.List<OrderBy> getOrderBy() {
        return this.orderBy;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return startTime
     */
    public String getStartTime() {
        return this.startTime;
    }

    public static final class Builder extends Request.Builder<CreateAuditLogExportRequest, Builder> {
        private String clientToken; 
        private String DBInstanceId; 
        private String endTime; 
        private String exportFormat; 
        private java.util.List<String> fields; 
        private Filter filter; 
        private java.util.List<OrderBy> orderBy; 
        private String regionId; 
        private String startTime; 

        private Builder() {
            super();
        } 

        private Builder(CreateAuditLogExportRequest request) {
            super(request);
            this.clientToken = request.clientToken;
            this.DBInstanceId = request.DBInstanceId;
            this.endTime = request.endTime;
            this.exportFormat = request.exportFormat;
            this.fields = request.fields;
            this.filter = request.filter;
            this.orderBy = request.orderBy;
            this.regionId = request.regionId;
            this.startTime = request.startTime;
        } 

        /**
         * <p>The idempotency token. The same token for the same instance returns the same export task.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example-export-request-1</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The instance ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>rm-example</p>
         */
        public Builder DBInstanceId(String DBInstanceId) {
            this.putQueryParameter("DBInstanceId", DBInstanceId);
            this.DBInstanceId = DBInstanceId;
            return this;
        }

        /**
         * <p>The end time of the export task. The time must be in RFC 3339 format.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T00:00:00Z</p>
         */
        public Builder endTime(String endTime) {
            this.putQueryParameter("EndTime", endTime);
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>The export format. Valid values: CSV, JSONL, and PARQUET. Default value: CSV.</p>
         * 
         * <strong>example:</strong>
         * <p>CSV</p>
         */
        public Builder exportFormat(String exportFormat) {
            this.putQueryParameter("ExportFormat", exportFormat);
            this.exportFormat = exportFormat;
            return this;
        }

        /**
         * <p>The list of fields to export.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;account&quot;,&quot;db_name&quot;,&quot;sql_command_type&quot;]</p>
         */
        public Builder fields(java.util.List<String> fields) {
            String fieldsShrink = shrink(fields, "Fields", "json");
            this.putQueryParameter("Fields", fieldsShrink);
            this.fields = fields;
            return this;
        }

        /**
         * <p>The filter conditions. The conditions must be consistent with those in QueryAuditLogs.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Operator&quot;:&quot;EQ&quot;,&quot;Field&quot;:&quot;account&quot;,&quot;Value&quot;:&quot;example_user&quot;,&quot;Values&quot;:[&quot;example_user&quot;],&quot;Filters&quot;:[{&quot;Operator&quot;:&quot;EQ&quot;,&quot;Field&quot;:&quot;account&quot;,&quot;Value&quot;:&quot;example_user&quot;}]}</p>
         */
        public Builder filter(Filter filter) {
            String filterShrink = shrink(filter, "Filter", "json");
            this.putQueryParameter("Filter", filterShrink);
            this.filter = filter;
            return this;
        }

        /**
         * <p>The list of sorting rules.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;Field&quot;:&quot;account&quot;,&quot;Direction&quot;:&quot;DESC&quot;}]</p>
         */
        public Builder orderBy(java.util.List<OrderBy> orderBy) {
            String orderByShrink = shrink(orderBy, "OrderBy", "json");
            this.putQueryParameter("OrderBy", orderByShrink);
            this.orderBy = orderBy;
            return this;
        }

        /**
         * <p>The region ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The start time of the export task. The time must be in RFC 3339 format.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T00:00:00Z</p>
         */
        public Builder startTime(String startTime) {
            this.putQueryParameter("StartTime", startTime);
            this.startTime = startTime;
            return this;
        }

        @Override
        public CreateAuditLogExportRequest build() {
            return new CreateAuditLogExportRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateAuditLogExportRequest} extends {@link TeaModel}
     *
     * <p>CreateAuditLogExportRequest</p>
     */
    public static class Filters extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Field")
        private String field;

        @com.aliyun.core.annotation.NameInMap("Operator")
        private String operator;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private Filters(Builder builder) {
            this.field = builder.field;
            this.operator = builder.operator;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Filters create() {
            return builder().build();
        }

        /**
         * @return field
         */
        public String getField() {
            return this.field;
        }

        /**
         * @return operator
         */
        public String getOperator() {
            return this.operator;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String field; 
            private String operator; 
            private String value; 

            private Builder() {
            } 

            private Builder(Filters model) {
                this.field = model.field;
                this.operator = model.operator;
                this.value = model.value;
            } 

            /**
             * <p>The field name allowed by the current schema. This field is not used for logical filter operators.</p>
             * 
             * <strong>example:</strong>
             * <p>account</p>
             */
            public Builder field(String field) {
                this.field = field;
                return this;
            }

            /**
             * <p>The filter operator. Use the SupportedOperators for the field in the current schema. Logical conditions support only one level of scalar subconditions.</p>
             * 
             * <strong>example:</strong>
             * <p>EQ</p>
             */
            public Builder operator(String operator) {
                this.operator = operator;
                return this;
            }

            /**
             * <p>The value used for single-value filtering, encoded as a string based on the field type. This parameter is not used for IN, NOT_IN, or BETWEEN.</p>
             * 
             * <strong>example:</strong>
             * <p>example_user</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public Filters build() {
                return new Filters(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateAuditLogExportRequest} extends {@link TeaModel}
     *
     * <p>CreateAuditLogExportRequest</p>
     */
    public static class Filter extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Field")
        private String field;

        @com.aliyun.core.annotation.NameInMap("Filters")
        private java.util.List<Filters> filters;

        @com.aliyun.core.annotation.NameInMap("Operator")
        private String operator;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        @com.aliyun.core.annotation.NameInMap("Values")
        private java.util.List<String> values;

        private Filter(Builder builder) {
            this.field = builder.field;
            this.filters = builder.filters;
            this.operator = builder.operator;
            this.value = builder.value;
            this.values = builder.values;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Filter create() {
            return builder().build();
        }

        /**
         * @return field
         */
        public String getField() {
            return this.field;
        }

        /**
         * @return filters
         */
        public java.util.List<Filters> getFilters() {
            return this.filters;
        }

        /**
         * @return operator
         */
        public String getOperator() {
            return this.operator;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        /**
         * @return values
         */
        public java.util.List<String> getValues() {
            return this.values;
        }

        public static final class Builder {
            private String field; 
            private java.util.List<Filters> filters; 
            private String operator; 
            private String value; 
            private java.util.List<String> values; 

            private Builder() {
            } 

            private Builder(Filter model) {
                this.field = model.field;
                this.filters = model.filters;
                this.operator = model.operator;
                this.value = model.value;
                this.values = model.values;
            } 

            /**
             * <p>The field name allowed by the current schema. This field is not used for logical filter operators.</p>
             * 
             * <strong>example:</strong>
             * <p>account</p>
             */
            public Builder field(String field) {
                this.field = field;
                return this;
            }

            /**
             * <p>The one-level scalar subconditions for AND, OR, and NOT.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;Operator&quot;:&quot;EQ&quot;,&quot;Field&quot;:&quot;account&quot;,&quot;Value&quot;:&quot;example_user&quot;}]</p>
             */
            public Builder filters(java.util.List<Filters> filters) {
                this.filters = filters;
                return this;
            }

            /**
             * <p>The filter operator. Use the SupportedOperators for the field in the current schema. Logical conditions support only one level of scalar subconditions.</p>
             * 
             * <strong>example:</strong>
             * <p>EQ</p>
             */
            public Builder operator(String operator) {
                this.operator = operator;
                return this;
            }

            /**
             * <p>The value used for single-value filtering, encoded as a string based on the field type. This parameter is not used for IN, NOT_IN, or BETWEEN.</p>
             * 
             * <strong>example:</strong>
             * <p>example_user</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            /**
             * <p>The list of values for IN, NOT_IN, or BETWEEN. For BETWEEN, two boundary values are used.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;example_user&quot;]</p>
             */
            public Builder values(java.util.List<String> values) {
                this.values = values;
                return this;
            }

            public Filter build() {
                return new Filter(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateAuditLogExportRequest} extends {@link TeaModel}
     *
     * <p>CreateAuditLogExportRequest</p>
     */
    public static class OrderBy extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Direction")
        private String direction;

        @com.aliyun.core.annotation.NameInMap("Field")
        private String field;

        private OrderBy(Builder builder) {
            this.direction = builder.direction;
            this.field = builder.field;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OrderBy create() {
            return builder().build();
        }

        /**
         * @return direction
         */
        public String getDirection() {
            return this.direction;
        }

        /**
         * @return field
         */
        public String getField() {
            return this.field;
        }

        public static final class Builder {
            private String direction; 
            private String field; 

            private Builder() {
            } 

            private Builder(OrderBy model) {
                this.direction = model.direction;
                this.field = model.field;
            } 

            /**
             * <p>The sort direction. Valid values: ASC and DESC. The value must be consistent with the sort fields allowed by the current operation.</p>
             * 
             * <strong>example:</strong>
             * <p>DESC</p>
             */
            public Builder direction(String direction) {
                this.direction = direction;
                return this;
            }

            /**
             * <p>The field name allowed by the current schema. This field is not used for logical filter operators.</p>
             * 
             * <strong>example:</strong>
             * <p>account</p>
             */
            public Builder field(String field) {
                this.field = field;
                return this;
            }

            public OrderBy build() {
                return new OrderBy(this);
            } 

        } 

    }
}
