// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cloudauth20190307.models;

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
 * {@link VehicleInsureQueryResponseBody} extends {@link TeaModel}
 *
 * <p>VehicleInsureQueryResponseBody</p>
 */
public class VehicleInsureQueryResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("ResultObject")
    private ResultObject resultObject;

    private VehicleInsureQueryResponseBody(Builder builder) {
        this.code = builder.code;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.resultObject = builder.resultObject;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static VehicleInsureQueryResponseBody create() {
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
     * @return resultObject
     */
    public ResultObject getResultObject() {
        return this.resultObject;
    }

    public static final class Builder {
        private String code; 
        private String message; 
        private String requestId; 
        private ResultObject resultObject; 

        private Builder() {
        } 

        private Builder(VehicleInsureQueryResponseBody model) {
            this.code = model.code;
            this.message = model.message;
            this.requestId = model.requestId;
            this.resultObject = model.resultObject;
        } 

        /**
         * <p>The return code. A value of 200 indicates success, and other values indicate failure.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The response message for the request.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>5A6229C0-E156-48E4-B6EC-0F52********</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The returned result.</p>
         */
        public Builder resultObject(ResultObject resultObject) {
            this.resultObject = resultObject;
            return this;
        }

        public VehicleInsureQueryResponseBody build() {
            return new VehicleInsureQueryResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link VehicleInsureQueryResponseBody} extends {@link TeaModel}
     *
     * <p>VehicleInsureQueryResponseBody</p>
     */
    public static class ResultObject extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BizCode")
        private String bizCode;

        @com.aliyun.core.annotation.NameInMap("VehicleInfo")
        private String vehicleInfo;

        private ResultObject(Builder builder) {
            this.bizCode = builder.bizCode;
            this.vehicleInfo = builder.vehicleInfo;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ResultObject create() {
            return builder().build();
        }

        /**
         * @return bizCode
         */
        public String getBizCode() {
            return this.bizCode;
        }

        /**
         * @return vehicleInfo
         */
        public String getVehicleInfo() {
            return this.vehicleInfo;
        }

        public static final class Builder {
            private String bizCode; 
            private String vehicleInfo; 

            private Builder() {
            } 

            private Builder(ResultObject model) {
                this.bizCode = model.bizCode;
                this.vehicleInfo = model.vehicleInfo;
            } 

            /**
             * <p>The verification result code. Valid values:</p>
             * <blockquote>
             * <ul>
             * <li>1: Record found (billable).</li>
             * <li>3: No record found (not billable).</li>
             * </ul>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder bizCode(String bizCode) {
                this.bizCode = bizCode;
                return this;
            }

            /**
             * <p>The insurance date information.</p>
             * 
             * <strong>example:</strong>
             * <p>{
             *     &quot;firstInsuranceDate&quot;: &quot;<strong><strong>-</strong>-<strong>&quot;,
             *     &quot;lastInsuranceDate&quot;: &quot;</strong></strong>-<strong>&quot;,
             *     &quot;latestInsuranceDate&quot;: &quot;****-</strong>&quot;,
             *     &quot;latestInsuranceDateStart&quot;: &quot;****-**&quot;
             *   }</p>
             */
            public Builder vehicleInfo(String vehicleInfo) {
                this.vehicleInfo = vehicleInfo;
                return this;
            }

            public ResultObject build() {
                return new ResultObject(this);
            } 

        } 

    }
}
