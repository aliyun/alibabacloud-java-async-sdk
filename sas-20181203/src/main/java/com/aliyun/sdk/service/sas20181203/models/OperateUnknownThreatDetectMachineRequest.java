// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link OperateUnknownThreatDetectMachineRequest} extends {@link RequestModel}
 *
 * <p>OperateUnknownThreatDetectMachineRequest</p>
 */
public class OperateUnknownThreatDetectMachineRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OperateType")
    private String operateType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UuidList")
    private java.util.List<String> uuidList;

    private OperateUnknownThreatDetectMachineRequest(Builder builder) {
        super(builder);
        this.operateType = builder.operateType;
        this.status = builder.status;
        this.uuidList = builder.uuidList;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static OperateUnknownThreatDetectMachineRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return operateType
     */
    public String getOperateType() {
        return this.operateType;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return uuidList
     */
    public java.util.List<String> getUuidList() {
        return this.uuidList;
    }

    public static final class Builder extends Request.Builder<OperateUnknownThreatDetectMachineRequest, Builder> {
        private String operateType; 
        private String status; 
        private java.util.List<String> uuidList; 

        private Builder() {
            super();
        } 

        private Builder(OperateUnknownThreatDetectMachineRequest request) {
            super(request);
            this.operateType = request.operateType;
            this.status = request.status;
            this.uuidList = request.uuidList;
        } 

        /**
         * <p>The operation type. Valid values:</p>
         * <ul>
         * <li><strong>restart_study</strong>: Restarts learning.</li>
         * <li><strong>increment_study</strong>: Performs incremental learning.</li>
         * <li><strong>change_status</strong>: Changes the status.</li>
         * </ul>
         * <p>This parameter is required. If it is not provided, the service returns InvalidOperateType (HTTP 400) with the error message &quot;operateType must not be null!&quot;.</p>
         * 
         * <strong>example:</strong>
         * <p>restart_study</p>
         */
        public Builder operateType(String operateType) {
            this.putQueryParameter("OperateType", operateType);
            this.operateType = operateType;
            return this;
        }

        /**
         * <p>The target status. Valid values:</p>
         * <ul>
         * <li><strong>monitoring</strong>: Alerting.</li>
         * <li><strong>blocking</strong>: Blocking.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>monitoring</p>
         */
        public Builder status(String status) {
            this.putQueryParameter("Status", status);
            this.status = status;
            return this;
        }

        /**
         * <p>The list of server UUIDs.</p>
         * <p>This parameter is required. If it is not provided, the service returns InvalidUuid (HTTP 400) with the error message &quot;uuid must not be null!&quot;.</p>
         * <p>The UUIDs must belong to registered server assets under the current account. You can obtain the UUIDs by calling the DescribeCloudCenterInstances operation. The assets must be connected to intelligent behavior analytics (unknown threat detection). The server verifies that each UUID has a corresponding server record under the current account. You cannot perform operations on assets that are not connected.</p>
         */
        public Builder uuidList(java.util.List<String> uuidList) {
            this.putQueryParameter("UuidList", uuidList);
            this.uuidList = uuidList;
            return this;
        }

        @Override
        public OperateUnknownThreatDetectMachineRequest build() {
            return new OperateUnknownThreatDetectMachineRequest(this);
        } 

    } 

}
