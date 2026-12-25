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
 * {@link GetFileDetectReportRequest} extends {@link RequestModel}
 *
 * <p>GetFileDetectReportRequest</p>
 */
public class GetFileDetectReportRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EventId")
    private Long eventId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Field")
    private String field;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FileHash")
    private String fileHash;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourceType")
    private String sourceType;

    private GetFileDetectReportRequest(Builder builder) {
        super(builder);
        this.eventId = builder.eventId;
        this.field = builder.field;
        this.fileHash = builder.fileHash;
        this.lang = builder.lang;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.sourceType = builder.sourceType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetFileDetectReportRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return eventId
     */
    public Long getEventId() {
        return this.eventId;
    }

    /**
     * @return field
     */
    public String getField() {
        return this.field;
    }

    /**
     * @return fileHash
     */
    public String getFileHash() {
        return this.fileHash;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return sourceType
     */
    public String getSourceType() {
        return this.sourceType;
    }

    public static final class Builder extends Request.Builder<GetFileDetectReportRequest, Builder> {
        private Long eventId; 
        private String field; 
        private String fileHash; 
        private String lang; 
        private Long resourceDirectoryAccountId; 
        private String sourceType; 

        private Builder() {
            super();
        } 

        private Builder(GetFileDetectReportRequest request) {
            super(request);
            this.eventId = request.eventId;
            this.field = request.field;
            this.fileHash = request.fileHash;
            this.lang = request.lang;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.sourceType = request.sourceType;
        } 

        /**
         * <p>The ID of the event associated with the detected file. You must specify at least one of the EventId and FileHash parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>81****</p>
         */
        public Builder eventId(Long eventId) {
            this.putQueryParameter("EventId", eventId);
            this.eventId = eventId;
            return this;
        }

        /**
         * <p>The fields to query. You can specify multiple values separated by commas.</p>
         * <p>Valid values:</p>
         * <ul>
         * <li><p><strong>ThreatTypes</strong>: the type of the threat intelligence event.</p>
         * </li>
         * <li><p><strong>Intelligences</strong>: the threat intelligence event.</p>
         * </li>
         * <li><p><strong>ThreatLevel</strong>: the threat intelligence level.</p>
         * </li>
         * <li><p><strong>Basic</strong>: the basic information of the report, such as the scan result.</p>
         * </li>
         * <li><p><strong>Sandbox</strong>: the detailed detection report of the cloud sandbox.</p>
         * </li>
         * </ul>
         * <p>Note: The preceding values may not be accepted when SourceType is set to object_scan. Verify the available values by calling the operation without the Field parameter, or contact the product team to confirm the valid values.</p>
         * 
         * <strong>example:</strong>
         * <p>Basic,ThreatTypes,Intelligences,Sandbox</p>
         */
        public Builder field(String field) {
            this.putQueryParameter("Field", field);
            this.field = field;
            return this;
        }

        /**
         * <p>The hash value of the file to be detected. You must specify at least one of the EventId and FileHash parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>b63917332950e5d219d0737ffe31****</p>
         */
        public Builder fileHash(String fileHash) {
            this.putQueryParameter("FileHash", fileHash);
            this.fileHash = fileHash;
            return this;
        }

        /**
         * <p>The language of the request and response. Valid values:</p>
         * <ul>
         * <li><strong>zh</strong>: Chinese</li>
         * <li><strong>en</strong>: English</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>en</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * ResourceDirectoryAccountId.
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        /**
         * <p>The type of the data source. Valid values:</p>
         * <ul>
         * <li><strong>machine</strong>: alerts for hosts.</li>
         * <li><strong>object_scan</strong>: alerts for file detection.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>object_scan</p>
         */
        public Builder sourceType(String sourceType) {
            this.putQueryParameter("SourceType", sourceType);
            this.sourceType = sourceType;
            return this;
        }

        @Override
        public GetFileDetectReportRequest build() {
            return new GetFileDetectReportRequest(this);
        } 

    } 

}
