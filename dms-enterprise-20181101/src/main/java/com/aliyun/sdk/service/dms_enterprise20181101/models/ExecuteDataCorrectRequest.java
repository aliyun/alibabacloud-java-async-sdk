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
 * {@link ExecuteDataCorrectRequest} extends {@link RequestModel}
 *
 * <p>ExecuteDataCorrectRequest</p>
 */
public class ExecuteDataCorrectRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ActionDetail")
    private java.util.Map<String, ?> actionDetail;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OrderId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long orderId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RealLoginUserUid")
    private String realLoginUserUid;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Tid")
    private String tid;

    private ExecuteDataCorrectRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.actionDetail = builder.actionDetail;
        this.orderId = builder.orderId;
        this.realLoginUserUid = builder.realLoginUserUid;
        this.tid = builder.tid;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ExecuteDataCorrectRequest create() {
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
     * @return actionDetail
     */
    public java.util.Map<String, ?> getActionDetail() {
        return this.actionDetail;
    }

    /**
     * @return orderId
     */
    public Long getOrderId() {
        return this.orderId;
    }

    /**
     * @return realLoginUserUid
     */
    public String getRealLoginUserUid() {
        return this.realLoginUserUid;
    }

    /**
     * @return tid
     */
    public String getTid() {
        return this.tid;
    }

    public static final class Builder extends Request.Builder<ExecuteDataCorrectRequest, Builder> {
        private String regionId; 
        private java.util.Map<String, ?> actionDetail; 
        private Long orderId; 
        private String realLoginUserUid; 
        private String tid; 

        private Builder() {
            super();
        } 

        private Builder(ExecuteDataCorrectRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.actionDetail = request.actionDetail;
            this.orderId = request.orderId;
            this.realLoginUserUid = request.realLoginUserUid;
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
         * <p>Parameters for executing the data change:</p>
         * <pre><code>json
         * &quot;actionDetail&quot; : {
         *     &quot;grayType&quot;: &quot;FIRST&quot;, // Grayscale type. Valid values: &quot;NONE&quot;, &quot;FIRST&quot;, and &quot;EACH&quot;. NONE means no grayscale. FIRST means pause after the first SQL statement runs successfully. EACH means pause after each SQL statement runs successfully.
         *     &quot;startTime&quot; :&quot;2021-07-01 00:00:00&quot;, // Start time for scheduled execution. Omit this parameter if you run immediately.
         *     &quot;endTime&quot; : &quot;2021-07-01 01:00:00&quot;, // End time for scheduled execution. Omit this parameter if you run immediately.
         *     &quot;transaction&quot; : false,  // Run in transaction mode.
         *     &quot;backupData&quot; : true, // Back up data.
         *     &quot;readOnlyCheckEnable&quot;: true // Enable primary/secondary check. Set to true to enable or false to disable.
         *   }
         * </code></pre>
         * 
         * <strong>example:</strong>
         * <p>{ &quot;grayType&quot;: &quot;FIRST&quot;,&quot;startTime&quot; : &quot;2021-07-01 00:00:00&quot;, &quot;endTime&quot; : &quot;2021-07-01 01:00:00&quot;, &quot;transaction&quot; : false, &quot;backupData&quot; : true,
         * &quot;readOnlyCheckEnable&quot;: true }</p>
         */
        public Builder actionDetail(java.util.Map<String, ?> actionDetail) {
            String actionDetailShrink = shrink(actionDetail, "ActionDetail", "json");
            this.putQueryParameter("ActionDetail", actionDetailShrink);
            this.actionDetail = actionDetail;
            return this;
        }

        /**
         * <p>Ticket ID. Call <a href="https://help.aliyun.com/document_detail/144643.html">ListOrders</a> to get this value.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>406****</p>
         */
        public Builder orderId(Long orderId) {
            this.putQueryParameter("OrderId", orderId);
            this.orderId = orderId;
            return this;
        }

        /**
         * <p>Alibaba Cloud account UID of the user who calls the API.</p>
         * 
         * <strong>example:</strong>
         * <p>21400447956867****</p>
         */
        public Builder realLoginUserUid(String realLoginUserUid) {
            this.putQueryParameter("RealLoginUserUid", realLoginUserUid);
            this.realLoginUserUid = realLoginUserUid;
            return this;
        }

        /**
         * <p>Tenant ID. Call <a href="https://help.aliyun.com/document_detail/198073.html">GetUserActiveTenant</a> to get this value.</p>
         * 
         * <strong>example:</strong>
         * <p>3***</p>
         */
        public Builder tid(String tid) {
            this.putQueryParameter("Tid", tid);
            this.tid = tid;
            return this;
        }

        @Override
        public ExecuteDataCorrectRequest build() {
            return new ExecuteDataCorrectRequest(this);
        } 

    } 

}
