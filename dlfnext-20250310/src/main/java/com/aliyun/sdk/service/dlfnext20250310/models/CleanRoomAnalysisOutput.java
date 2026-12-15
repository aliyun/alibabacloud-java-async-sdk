// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dlfnext20250310.models;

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
 * {@link CleanRoomAnalysisOutput} extends {@link TeaModel}
 *
 * <p>CleanRoomAnalysisOutput</p>
 */
public class CleanRoomAnalysisOutput extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("maxRows")
    private Long maxRows;

    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("outputDestination")
    private CleanRoomOutputDestination outputDestination;

    private CleanRoomAnalysisOutput(Builder builder) {
        this.maxRows = builder.maxRows;
        this.name = builder.name;
        this.outputDestination = builder.outputDestination;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CleanRoomAnalysisOutput create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return maxRows
     */
    public Long getMaxRows() {
        return this.maxRows;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return outputDestination
     */
    public CleanRoomOutputDestination getOutputDestination() {
        return this.outputDestination;
    }

    public static final class Builder {
        private Long maxRows; 
        private String name; 
        private CleanRoomOutputDestination outputDestination; 

        private Builder() {
        } 

        private Builder(CleanRoomAnalysisOutput model) {
            this.maxRows = model.maxRows;
            this.name = model.name;
            this.outputDestination = model.outputDestination;
        } 

        /**
         * <p>The maximum number of rows allowed for output in a single run. The value must be a positive integer ranging from 1 to 2147483646.</p>
         * 
         * <strong>example:</strong>
         * <p>10000</p>
         */
        public Builder maxRows(Long maxRows) {
            this.maxRows = maxRows;
            return this;
        }

        /**
         * <p>The name of the logical output table, which must match the regular expression [a-z][a-z0-9_]{0,127}. At runtime, a runId suffix is appended, and the data is written directly to the destination Paimon database configured by the workspace creator.</p>
         * 
         * <strong>example:</strong>
         * <p>overlap_summary</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The destination output database information frozen when the analysis version is submitted. This information is derived from the outputDestination configuration of the workspace creator and does not need to be specified when submitting an analysis request.</p>
         */
        public Builder outputDestination(CleanRoomOutputDestination outputDestination) {
            this.outputDestination = outputDestination;
            return this;
        }

        public CleanRoomAnalysisOutput build() {
            return new CleanRoomAnalysisOutput(this);
        } 

    } 

}
