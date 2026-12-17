// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.mts20140618.models;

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
 * {@link SubmitIProductionJobResponseBody} extends {@link TeaModel}
 *
 * <p>SubmitIProductionJobResponseBody</p>
 */
public class SubmitIProductionJobResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("JobId")
    private String jobId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Result")
    private String result;

    private SubmitIProductionJobResponseBody(Builder builder) {
        this.jobId = builder.jobId;
        this.requestId = builder.requestId;
        this.result = builder.result;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitIProductionJobResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return jobId
     */
    public String getJobId() {
        return this.jobId;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return result
     */
    public String getResult() {
        return this.result;
    }

    public static final class Builder {
        private String jobId; 
        private String requestId; 
        private String result; 

        private Builder() {
        } 

        private Builder(SubmitIProductionJobResponseBody model) {
            this.jobId = model.jobId;
            this.requestId = model.requestId;
            this.result = model.result;
        } 

        /**
         * <p>The job ID. Save this ID for use when calling other operations.</p>
         * 
         * <strong>example:</strong>
         * <p>39f8e0bc005e4f309379701645f4****</p>
         */
        public Builder jobId(String jobId) {
            this.jobId = jobId;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>5210DBB0-E327-4D45-ADBC-0B83C8796E26</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The returned result. The result varies depending on the algorithm. For more information, see <a href="https://help.aliyun.com/document_detail/352026.html">Supplementary description of intelligent production operation parameters</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>{ &quot;Code&quot;:&quot;Success&quot;, &quot;Details&quot;:[], &quot;FunctionName&quot;:&quot;ImageCartoonize&quot;, &quot;JobId&quot;:&quot;39f8e0bc005e4f309379701645f4****&quot;, &quot;Message&quot;:&quot;success&quot;, &quot;State&quot;:&quot;Success&quot;, &quot;Type&quot;:&quot;IProduction&quot; }</p>
         */
        public Builder result(String result) {
            this.result = result;
            return this;
        }

        public SubmitIProductionJobResponseBody build() {
            return new SubmitIProductionJobResponseBody(this);
        } 

    } 

}
