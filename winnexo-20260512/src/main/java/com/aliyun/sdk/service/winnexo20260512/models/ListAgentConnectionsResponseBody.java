// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.winnexo20260512.models;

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
 * {@link ListAgentConnectionsResponseBody} extends {@link TeaModel}
 *
 * <p>ListAgentConnectionsResponseBody</p>
 */
public class ListAgentConnectionsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("items")
    private java.util.List<Items> items;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("page")
    private Long page;

    @com.aliyun.core.annotation.NameInMap("pageSize")
    private Long pageSize;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("total")
    private Long total;

    private ListAgentConnectionsResponseBody(Builder builder) {
        this.code = builder.code;
        this.items = builder.items;
        this.message = builder.message;
        this.page = builder.page;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.total = builder.total;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAgentConnectionsResponseBody create() {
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
     * @return items
     */
    public java.util.List<Items> getItems() {
        return this.items;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return page
     */
    public Long getPage() {
        return this.page;
    }

    /**
     * @return pageSize
     */
    public Long getPageSize() {
        return this.pageSize;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return total
     */
    public Long getTotal() {
        return this.total;
    }

    public static final class Builder {
        private String code; 
        private java.util.List<Items> items; 
        private String message; 
        private Long page; 
        private Long pageSize; 
        private String requestId; 
        private Long total; 

        private Builder() {
        } 

        private Builder(ListAgentConnectionsResponseBody model) {
            this.code = model.code;
            this.items = model.items;
            this.message = model.message;
            this.page = model.page;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.total = model.total;
        } 

        /**
         * <p>The business status code. A value of 200 indicates success. A backend error code (ERR.* or InvalidParameter.*) indicates failure.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The list of application connections on the current page.</p>
         */
        public Builder items(java.util.List<Items> items) {
            this.items = items;
            return this;
        }

        /**
         * <p>The error message. This field is empty if the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder page(Long page) {
            this.page = page;
            return this;
        }

        /**
         * <p>The number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder pageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The request tracking ID.</p>
         * 
         * <strong>example:</strong>
         * <p>019FF406-1B10-0065-A97D-2D1920C2A03D</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of visible connections that meet the filter conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder total(Long total) {
            this.total = total;
            return this;
        }

        public ListAgentConnectionsResponseBody build() {
            return new ListAgentConnectionsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListAgentConnectionsResponseBody} extends {@link TeaModel}
     *
     * <p>ListAgentConnectionsResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("available")
        private Boolean available;

        @com.aliyun.core.annotation.NameInMap("connectionCode")
        private String connectionCode;

        @com.aliyun.core.annotation.NameInMap("connectionId")
        private String connectionId;

        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("unavailableReason")
        private String unavailableReason;

        private Items(Builder builder) {
            this.available = builder.available;
            this.connectionCode = builder.connectionCode;
            this.connectionId = builder.connectionId;
            this.description = builder.description;
            this.name = builder.name;
            this.status = builder.status;
            this.unavailableReason = builder.unavailableReason;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return available
         */
        public Boolean getAvailable() {
            return this.available;
        }

        /**
         * @return connectionCode
         */
        public String getConnectionCode() {
            return this.connectionCode;
        }

        /**
         * @return connectionId
         */
        public String getConnectionId() {
            return this.connectionId;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return unavailableReason
         */
        public String getUnavailableReason() {
            return this.unavailableReason;
        }

        public static final class Builder {
            private Boolean available; 
            private String connectionCode; 
            private String connectionId; 
            private String description; 
            private String name; 
            private String status; 
            private String unavailableReason; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.available = model.available;
                this.connectionCode = model.connectionCode;
                this.connectionId = model.connectionId;
                this.description = model.description;
                this.name = model.name;
                this.status = model.status;
                this.unavailableReason = model.unavailableReason;
            } 

            /**
             * <p>Indicates whether the current user can select this connection.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder available(Boolean available) {
                this.available = available;
                return this;
            }

            /**
             * <p>The connection code of the application snippet.</p>
             * 
             * <strong>example:</strong>
             * <p>quickbi</p>
             */
            public Builder connectionCode(String connectionCode) {
                this.connectionCode = connectionCode;
                return this;
            }

            /**
             * <p>The environment identifier of the connection. If this field has a value, pass it along with the connection code.</p>
             * 
             * <strong>example:</strong>
             * <p>env_101</p>
             */
            public Builder connectionId(String connectionId) {
                this.connectionId = connectionId;
                return this;
            }

            /**
             * <p>The description of the application connection.</p>
             * 
             * <strong>example:</strong>
             * <p>Query sales data</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The display name of the application connection.</p>
             * 
             * <strong>example:</strong>
             * <p>Sales Report</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The connection status of the current user. Valid values: ACTIVE: connected. INACTIVE: pending configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>ACTIVE</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The reason why the connection is unavailable and the suggested solution.</p>
             * 
             * <strong>example:</strong>
             * <p>The connection is disabled. Enable it first</p>
             */
            public Builder unavailableReason(String unavailableReason) {
                this.unavailableReason = unavailableReason;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
}
