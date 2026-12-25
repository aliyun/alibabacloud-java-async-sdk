// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dms_enterprise20181101.models;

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
 * {@link AddLogicTableRouteConfigRequest} extends {@link RequestModel}
 *
 * <p>AddLogicTableRouteConfigRequest</p>
 */
public class AddLogicTableRouteConfigRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RouteExpr")
    @com.aliyun.core.annotation.Validation(required = true)
    private String routeExpr;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RouteKey")
    @com.aliyun.core.annotation.Validation(required = true)
    private String routeKey;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TableId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long tableId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Tid")
    @com.aliyun.core.annotation.Validation(minimum = 1)
    private Long tid;

    private AddLogicTableRouteConfigRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.routeExpr = builder.routeExpr;
        this.routeKey = builder.routeKey;
        this.tableId = builder.tableId;
        this.tid = builder.tid;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AddLogicTableRouteConfigRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return routeExpr
     */
    public String getRouteExpr() {
        return this.routeExpr;
    }

    /**
     * @return routeKey
     */
    public String getRouteKey() {
        return this.routeKey;
    }

    /**
     * @return tableId
     */
    public Long getTableId() {
        return this.tableId;
    }

    /**
     * @return tid
     */
    public Long getTid() {
        return this.tid;
    }

    public static final class Builder extends Request.Builder<AddLogicTableRouteConfigRequest, Builder> {
        private String regionId; 
        private String routeExpr; 
        private String routeKey; 
        private Long tableId; 
        private Long tid; 

        private Builder() {
            super();
        } 

        private Builder(AddLogicTableRouteConfigRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.routeExpr = request.routeExpr;
            this.routeKey = request.routeKey;
            this.tableId = request.tableId;
            this.tid = request.tid;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The expression of the routing algorithm. You can refer to the DMS documentation to configure the routing algorithm expression. For more information, see <a href="https://help.aliyun.com/document_detail/107594.html">Routing algorithm configuration</a>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>#id#%16</p>
         */
        public Builder routeExpr(String routeExpr) {
            this.putQueryParameter("RouteExpr", routeExpr);
            this.routeExpr = routeExpr;
            return this;
        }

        /**
         * <p>The unique key of the routing algorithm.</p>
         * <blockquote>
         * <ul>
         * <li>You can define a custom route algorithm unique key without any format constraints.</li>
         * <li>The unique keys of routing algorithm configurations under the same logical table must be unique.</li>
         * </ul>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>id-hash-mod16</p>
         */
        public Builder routeKey(String routeKey) {
            this.putQueryParameter("RouteKey", routeKey);
            this.routeKey = routeKey;
            return this;
        }

        /**
         * <p>The ID of the table in the logical database. You can call the <a href="https://help.aliyun.com/document_detail/141875.html">ListLogicTables</a> operation to obtain the value of this parameter.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>4****</p>
         */
        public Builder tableId(Long tableId) {
            this.putQueryParameter("TableId", tableId);
            this.tableId = tableId;
            return this;
        }

        /**
         * <p>The tenant ID. You can call the <a href="https://help.aliyun.com/document_detail/198073.html">GetUserActiveTenant</a> operation to obtain the value of this parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>4***</p>
         */
        public Builder tid(Long tid) {
            this.putQueryParameter("Tid", tid);
            this.tid = tid;
            return this;
        }

        @Override
        public AddLogicTableRouteConfigRequest build() {
            return new AddLogicTableRouteConfigRequest(this);
        } 

    } 

}
