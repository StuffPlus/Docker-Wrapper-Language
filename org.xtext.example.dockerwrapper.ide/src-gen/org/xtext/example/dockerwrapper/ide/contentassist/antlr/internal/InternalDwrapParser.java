package org.xtext.example.dockerwrapper.ide.contentassist.antlr.internal;

import java.io.InputStream;
import org.eclipse.xtext.*;
import org.eclipse.xtext.parser.*;
import org.eclipse.xtext.parser.impl.*;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.parser.antlr.XtextTokenStream;
import org.eclipse.xtext.parser.antlr.XtextTokenStream.HiddenTokens;
import org.eclipse.xtext.ide.editor.contentassist.antlr.internal.AbstractInternalContentAssistParser;
import org.eclipse.xtext.ide.editor.contentassist.antlr.internal.DFA;
import org.xtext.example.dockerwrapper.services.DwrapGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalDwrapParser extends AbstractInternalContentAssistParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_ID", "RULE_STRING", "RULE_INT", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'Service'", "'type:'", "'exposing'", "'port:'", "'version:'", "'depends'", "'on'", "'.'", "'maps'", "'to'", "'host'", "'port'", "'env'", "'='", "'mounts'", "'replicas'"
    };
    public static final int RULE_STRING=5;
    public static final int RULE_SL_COMMENT=8;
    public static final int T__19=19;
    public static final int T__15=15;
    public static final int T__16=16;
    public static final int T__17=17;
    public static final int T__18=18;
    public static final int T__11=11;
    public static final int T__12=12;
    public static final int T__13=13;
    public static final int T__14=14;
    public static final int EOF=-1;
    public static final int RULE_ID=4;
    public static final int RULE_WS=9;
    public static final int RULE_ANY_OTHER=10;
    public static final int T__26=26;
    public static final int RULE_INT=6;
    public static final int T__22=22;
    public static final int RULE_ML_COMMENT=7;
    public static final int T__23=23;
    public static final int T__24=24;
    public static final int T__25=25;
    public static final int T__20=20;
    public static final int T__21=21;

    // delegates
    // delegators


        public InternalDwrapParser(TokenStream input) {
            this(input, new RecognizerSharedState());
        }
        public InternalDwrapParser(TokenStream input, RecognizerSharedState state) {
            super(input, state);
             
        }
        

    public String[] getTokenNames() { return InternalDwrapParser.tokenNames; }
    public String getGrammarFileName() { return "InternalDwrap.g"; }


    	private DwrapGrammarAccess grammarAccess;

    	public void setGrammarAccess(DwrapGrammarAccess grammarAccess) {
    		this.grammarAccess = grammarAccess;
    	}

    	@Override
    	protected Grammar getGrammar() {
    		return grammarAccess.getGrammar();
    	}

    	@Override
    	protected String getValueForTokenName(String tokenName) {
    		return tokenName;
    	}



    // $ANTLR start "entryRuleArchitecture"
    // InternalDwrap.g:53:1: entryRuleArchitecture : ruleArchitecture EOF ;
    public final void entryRuleArchitecture() throws RecognitionException {
        try {
            // InternalDwrap.g:54:1: ( ruleArchitecture EOF )
            // InternalDwrap.g:55:1: ruleArchitecture EOF
            {
             before(grammarAccess.getArchitectureRule()); 
            pushFollow(FOLLOW_1);
            ruleArchitecture();

            state._fsp--;

             after(grammarAccess.getArchitectureRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleArchitecture"


    // $ANTLR start "ruleArchitecture"
    // InternalDwrap.g:62:1: ruleArchitecture : ( ( rule__Architecture__StatementsAssignment )* ) ;
    public final void ruleArchitecture() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:66:2: ( ( ( rule__Architecture__StatementsAssignment )* ) )
            // InternalDwrap.g:67:2: ( ( rule__Architecture__StatementsAssignment )* )
            {
            // InternalDwrap.g:67:2: ( ( rule__Architecture__StatementsAssignment )* )
            // InternalDwrap.g:68:3: ( rule__Architecture__StatementsAssignment )*
            {
             before(grammarAccess.getArchitectureAccess().getStatementsAssignment()); 
            // InternalDwrap.g:69:3: ( rule__Architecture__StatementsAssignment )*
            loop1:
            do {
                int alt1=2;
                int LA1_0 = input.LA(1);

                if ( (LA1_0==RULE_ID||LA1_0==11) ) {
                    alt1=1;
                }


                switch (alt1) {
            	case 1 :
            	    // InternalDwrap.g:69:4: rule__Architecture__StatementsAssignment
            	    {
            	    pushFollow(FOLLOW_3);
            	    rule__Architecture__StatementsAssignment();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop1;
                }
            } while (true);

             after(grammarAccess.getArchitectureAccess().getStatementsAssignment()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleArchitecture"


    // $ANTLR start "entryRuleStatement"
    // InternalDwrap.g:78:1: entryRuleStatement : ruleStatement EOF ;
    public final void entryRuleStatement() throws RecognitionException {
        try {
            // InternalDwrap.g:79:1: ( ruleStatement EOF )
            // InternalDwrap.g:80:1: ruleStatement EOF
            {
             before(grammarAccess.getStatementRule()); 
            pushFollow(FOLLOW_1);
            ruleStatement();

            state._fsp--;

             after(grammarAccess.getStatementRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleStatement"


    // $ANTLR start "ruleStatement"
    // InternalDwrap.g:87:1: ruleStatement : ( ( rule__Statement__Alternatives ) ) ;
    public final void ruleStatement() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:91:2: ( ( ( rule__Statement__Alternatives ) ) )
            // InternalDwrap.g:92:2: ( ( rule__Statement__Alternatives ) )
            {
            // InternalDwrap.g:92:2: ( ( rule__Statement__Alternatives ) )
            // InternalDwrap.g:93:3: ( rule__Statement__Alternatives )
            {
             before(grammarAccess.getStatementAccess().getAlternatives()); 
            // InternalDwrap.g:94:3: ( rule__Statement__Alternatives )
            // InternalDwrap.g:94:4: rule__Statement__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__Statement__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getStatementAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleStatement"


    // $ANTLR start "entryRuleService"
    // InternalDwrap.g:103:1: entryRuleService : ruleService EOF ;
    public final void entryRuleService() throws RecognitionException {
        try {
            // InternalDwrap.g:104:1: ( ruleService EOF )
            // InternalDwrap.g:105:1: ruleService EOF
            {
             before(grammarAccess.getServiceRule()); 
            pushFollow(FOLLOW_1);
            ruleService();

            state._fsp--;

             after(grammarAccess.getServiceRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleService"


    // $ANTLR start "ruleService"
    // InternalDwrap.g:112:1: ruleService : ( ( rule__Service__Group__0 ) ) ;
    public final void ruleService() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:116:2: ( ( ( rule__Service__Group__0 ) ) )
            // InternalDwrap.g:117:2: ( ( rule__Service__Group__0 ) )
            {
            // InternalDwrap.g:117:2: ( ( rule__Service__Group__0 ) )
            // InternalDwrap.g:118:3: ( rule__Service__Group__0 )
            {
             before(grammarAccess.getServiceAccess().getGroup()); 
            // InternalDwrap.g:119:3: ( rule__Service__Group__0 )
            // InternalDwrap.g:119:4: rule__Service__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Service__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getServiceAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleService"


    // $ANTLR start "entryRuleDependency"
    // InternalDwrap.g:128:1: entryRuleDependency : ruleDependency EOF ;
    public final void entryRuleDependency() throws RecognitionException {
        try {
            // InternalDwrap.g:129:1: ( ruleDependency EOF )
            // InternalDwrap.g:130:1: ruleDependency EOF
            {
             before(grammarAccess.getDependencyRule()); 
            pushFollow(FOLLOW_1);
            ruleDependency();

            state._fsp--;

             after(grammarAccess.getDependencyRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleDependency"


    // $ANTLR start "ruleDependency"
    // InternalDwrap.g:137:1: ruleDependency : ( ( rule__Dependency__Group__0 ) ) ;
    public final void ruleDependency() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:141:2: ( ( ( rule__Dependency__Group__0 ) ) )
            // InternalDwrap.g:142:2: ( ( rule__Dependency__Group__0 ) )
            {
            // InternalDwrap.g:142:2: ( ( rule__Dependency__Group__0 ) )
            // InternalDwrap.g:143:3: ( rule__Dependency__Group__0 )
            {
             before(grammarAccess.getDependencyAccess().getGroup()); 
            // InternalDwrap.g:144:3: ( rule__Dependency__Group__0 )
            // InternalDwrap.g:144:4: rule__Dependency__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Dependency__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getDependencyAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleDependency"


    // $ANTLR start "entryRuleMapping"
    // InternalDwrap.g:153:1: entryRuleMapping : ruleMapping EOF ;
    public final void entryRuleMapping() throws RecognitionException {
        try {
            // InternalDwrap.g:154:1: ( ruleMapping EOF )
            // InternalDwrap.g:155:1: ruleMapping EOF
            {
             before(grammarAccess.getMappingRule()); 
            pushFollow(FOLLOW_1);
            ruleMapping();

            state._fsp--;

             after(grammarAccess.getMappingRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleMapping"


    // $ANTLR start "ruleMapping"
    // InternalDwrap.g:162:1: ruleMapping : ( ( rule__Mapping__Group__0 ) ) ;
    public final void ruleMapping() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:166:2: ( ( ( rule__Mapping__Group__0 ) ) )
            // InternalDwrap.g:167:2: ( ( rule__Mapping__Group__0 ) )
            {
            // InternalDwrap.g:167:2: ( ( rule__Mapping__Group__0 ) )
            // InternalDwrap.g:168:3: ( rule__Mapping__Group__0 )
            {
             before(grammarAccess.getMappingAccess().getGroup()); 
            // InternalDwrap.g:169:3: ( rule__Mapping__Group__0 )
            // InternalDwrap.g:169:4: rule__Mapping__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Mapping__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getMappingAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleMapping"


    // $ANTLR start "entryRuleEnvironmentVariable"
    // InternalDwrap.g:178:1: entryRuleEnvironmentVariable : ruleEnvironmentVariable EOF ;
    public final void entryRuleEnvironmentVariable() throws RecognitionException {
        try {
            // InternalDwrap.g:179:1: ( ruleEnvironmentVariable EOF )
            // InternalDwrap.g:180:1: ruleEnvironmentVariable EOF
            {
             before(grammarAccess.getEnvironmentVariableRule()); 
            pushFollow(FOLLOW_1);
            ruleEnvironmentVariable();

            state._fsp--;

             after(grammarAccess.getEnvironmentVariableRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleEnvironmentVariable"


    // $ANTLR start "ruleEnvironmentVariable"
    // InternalDwrap.g:187:1: ruleEnvironmentVariable : ( ( rule__EnvironmentVariable__Group__0 ) ) ;
    public final void ruleEnvironmentVariable() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:191:2: ( ( ( rule__EnvironmentVariable__Group__0 ) ) )
            // InternalDwrap.g:192:2: ( ( rule__EnvironmentVariable__Group__0 ) )
            {
            // InternalDwrap.g:192:2: ( ( rule__EnvironmentVariable__Group__0 ) )
            // InternalDwrap.g:193:3: ( rule__EnvironmentVariable__Group__0 )
            {
             before(grammarAccess.getEnvironmentVariableAccess().getGroup()); 
            // InternalDwrap.g:194:3: ( rule__EnvironmentVariable__Group__0 )
            // InternalDwrap.g:194:4: rule__EnvironmentVariable__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__EnvironmentVariable__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getEnvironmentVariableAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleEnvironmentVariable"


    // $ANTLR start "entryRuleVolume"
    // InternalDwrap.g:203:1: entryRuleVolume : ruleVolume EOF ;
    public final void entryRuleVolume() throws RecognitionException {
        try {
            // InternalDwrap.g:204:1: ( ruleVolume EOF )
            // InternalDwrap.g:205:1: ruleVolume EOF
            {
             before(grammarAccess.getVolumeRule()); 
            pushFollow(FOLLOW_1);
            ruleVolume();

            state._fsp--;

             after(grammarAccess.getVolumeRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleVolume"


    // $ANTLR start "ruleVolume"
    // InternalDwrap.g:212:1: ruleVolume : ( ( rule__Volume__Group__0 ) ) ;
    public final void ruleVolume() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:216:2: ( ( ( rule__Volume__Group__0 ) ) )
            // InternalDwrap.g:217:2: ( ( rule__Volume__Group__0 ) )
            {
            // InternalDwrap.g:217:2: ( ( rule__Volume__Group__0 ) )
            // InternalDwrap.g:218:3: ( rule__Volume__Group__0 )
            {
             before(grammarAccess.getVolumeAccess().getGroup()); 
            // InternalDwrap.g:219:3: ( rule__Volume__Group__0 )
            // InternalDwrap.g:219:4: rule__Volume__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Volume__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getVolumeAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleVolume"


    // $ANTLR start "entryRuleReplicaConfig"
    // InternalDwrap.g:228:1: entryRuleReplicaConfig : ruleReplicaConfig EOF ;
    public final void entryRuleReplicaConfig() throws RecognitionException {
        try {
            // InternalDwrap.g:229:1: ( ruleReplicaConfig EOF )
            // InternalDwrap.g:230:1: ruleReplicaConfig EOF
            {
             before(grammarAccess.getReplicaConfigRule()); 
            pushFollow(FOLLOW_1);
            ruleReplicaConfig();

            state._fsp--;

             after(grammarAccess.getReplicaConfigRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleReplicaConfig"


    // $ANTLR start "ruleReplicaConfig"
    // InternalDwrap.g:237:1: ruleReplicaConfig : ( ( rule__ReplicaConfig__Group__0 ) ) ;
    public final void ruleReplicaConfig() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:241:2: ( ( ( rule__ReplicaConfig__Group__0 ) ) )
            // InternalDwrap.g:242:2: ( ( rule__ReplicaConfig__Group__0 ) )
            {
            // InternalDwrap.g:242:2: ( ( rule__ReplicaConfig__Group__0 ) )
            // InternalDwrap.g:243:3: ( rule__ReplicaConfig__Group__0 )
            {
             before(grammarAccess.getReplicaConfigAccess().getGroup()); 
            // InternalDwrap.g:244:3: ( rule__ReplicaConfig__Group__0 )
            // InternalDwrap.g:244:4: rule__ReplicaConfig__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__ReplicaConfig__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getReplicaConfigAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleReplicaConfig"


    // $ANTLR start "rule__Statement__Alternatives"
    // InternalDwrap.g:252:1: rule__Statement__Alternatives : ( ( ruleService ) | ( ruleDependency ) | ( ruleMapping ) | ( ruleEnvironmentVariable ) | ( ruleVolume ) | ( ruleReplicaConfig ) );
    public final void rule__Statement__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:256:1: ( ( ruleService ) | ( ruleDependency ) | ( ruleMapping ) | ( ruleEnvironmentVariable ) | ( ruleVolume ) | ( ruleReplicaConfig ) )
            int alt2=6;
            int LA2_0 = input.LA(1);

            if ( (LA2_0==11) ) {
                alt2=1;
            }
            else if ( (LA2_0==RULE_ID) ) {
                switch ( input.LA(2) ) {
                case 26:
                    {
                    alt2=6;
                    }
                    break;
                case 25:
                    {
                    alt2=5;
                    }
                    break;
                case 16:
                    {
                    alt2=2;
                    }
                    break;
                case 23:
                    {
                    alt2=4;
                    }
                    break;
                case 19:
                    {
                    alt2=3;
                    }
                    break;
                default:
                    NoViableAltException nvae =
                        new NoViableAltException("", 2, 2, input);

                    throw nvae;
                }

            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 2, 0, input);

                throw nvae;
            }
            switch (alt2) {
                case 1 :
                    // InternalDwrap.g:257:2: ( ruleService )
                    {
                    // InternalDwrap.g:257:2: ( ruleService )
                    // InternalDwrap.g:258:3: ruleService
                    {
                     before(grammarAccess.getStatementAccess().getServiceParserRuleCall_0()); 
                    pushFollow(FOLLOW_2);
                    ruleService();

                    state._fsp--;

                     after(grammarAccess.getStatementAccess().getServiceParserRuleCall_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalDwrap.g:263:2: ( ruleDependency )
                    {
                    // InternalDwrap.g:263:2: ( ruleDependency )
                    // InternalDwrap.g:264:3: ruleDependency
                    {
                     before(grammarAccess.getStatementAccess().getDependencyParserRuleCall_1()); 
                    pushFollow(FOLLOW_2);
                    ruleDependency();

                    state._fsp--;

                     after(grammarAccess.getStatementAccess().getDependencyParserRuleCall_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalDwrap.g:269:2: ( ruleMapping )
                    {
                    // InternalDwrap.g:269:2: ( ruleMapping )
                    // InternalDwrap.g:270:3: ruleMapping
                    {
                     before(grammarAccess.getStatementAccess().getMappingParserRuleCall_2()); 
                    pushFollow(FOLLOW_2);
                    ruleMapping();

                    state._fsp--;

                     after(grammarAccess.getStatementAccess().getMappingParserRuleCall_2()); 

                    }


                    }
                    break;
                case 4 :
                    // InternalDwrap.g:275:2: ( ruleEnvironmentVariable )
                    {
                    // InternalDwrap.g:275:2: ( ruleEnvironmentVariable )
                    // InternalDwrap.g:276:3: ruleEnvironmentVariable
                    {
                     before(grammarAccess.getStatementAccess().getEnvironmentVariableParserRuleCall_3()); 
                    pushFollow(FOLLOW_2);
                    ruleEnvironmentVariable();

                    state._fsp--;

                     after(grammarAccess.getStatementAccess().getEnvironmentVariableParserRuleCall_3()); 

                    }


                    }
                    break;
                case 5 :
                    // InternalDwrap.g:281:2: ( ruleVolume )
                    {
                    // InternalDwrap.g:281:2: ( ruleVolume )
                    // InternalDwrap.g:282:3: ruleVolume
                    {
                     before(grammarAccess.getStatementAccess().getVolumeParserRuleCall_4()); 
                    pushFollow(FOLLOW_2);
                    ruleVolume();

                    state._fsp--;

                     after(grammarAccess.getStatementAccess().getVolumeParserRuleCall_4()); 

                    }


                    }
                    break;
                case 6 :
                    // InternalDwrap.g:287:2: ( ruleReplicaConfig )
                    {
                    // InternalDwrap.g:287:2: ( ruleReplicaConfig )
                    // InternalDwrap.g:288:3: ruleReplicaConfig
                    {
                     before(grammarAccess.getStatementAccess().getReplicaConfigParserRuleCall_5()); 
                    pushFollow(FOLLOW_2);
                    ruleReplicaConfig();

                    state._fsp--;

                     after(grammarAccess.getStatementAccess().getReplicaConfigParserRuleCall_5()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Statement__Alternatives"


    // $ANTLR start "rule__Service__Group__0"
    // InternalDwrap.g:297:1: rule__Service__Group__0 : rule__Service__Group__0__Impl rule__Service__Group__1 ;
    public final void rule__Service__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:301:1: ( rule__Service__Group__0__Impl rule__Service__Group__1 )
            // InternalDwrap.g:302:2: rule__Service__Group__0__Impl rule__Service__Group__1
            {
            pushFollow(FOLLOW_4);
            rule__Service__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Service__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Service__Group__0"


    // $ANTLR start "rule__Service__Group__0__Impl"
    // InternalDwrap.g:309:1: rule__Service__Group__0__Impl : ( 'Service' ) ;
    public final void rule__Service__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:313:1: ( ( 'Service' ) )
            // InternalDwrap.g:314:1: ( 'Service' )
            {
            // InternalDwrap.g:314:1: ( 'Service' )
            // InternalDwrap.g:315:2: 'Service'
            {
             before(grammarAccess.getServiceAccess().getServiceKeyword_0()); 
            match(input,11,FOLLOW_2); 
             after(grammarAccess.getServiceAccess().getServiceKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Service__Group__0__Impl"


    // $ANTLR start "rule__Service__Group__1"
    // InternalDwrap.g:324:1: rule__Service__Group__1 : rule__Service__Group__1__Impl rule__Service__Group__2 ;
    public final void rule__Service__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:328:1: ( rule__Service__Group__1__Impl rule__Service__Group__2 )
            // InternalDwrap.g:329:2: rule__Service__Group__1__Impl rule__Service__Group__2
            {
            pushFollow(FOLLOW_5);
            rule__Service__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Service__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Service__Group__1"


    // $ANTLR start "rule__Service__Group__1__Impl"
    // InternalDwrap.g:336:1: rule__Service__Group__1__Impl : ( ( rule__Service__NameAssignment_1 ) ) ;
    public final void rule__Service__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:340:1: ( ( ( rule__Service__NameAssignment_1 ) ) )
            // InternalDwrap.g:341:1: ( ( rule__Service__NameAssignment_1 ) )
            {
            // InternalDwrap.g:341:1: ( ( rule__Service__NameAssignment_1 ) )
            // InternalDwrap.g:342:2: ( rule__Service__NameAssignment_1 )
            {
             before(grammarAccess.getServiceAccess().getNameAssignment_1()); 
            // InternalDwrap.g:343:2: ( rule__Service__NameAssignment_1 )
            // InternalDwrap.g:343:3: rule__Service__NameAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Service__NameAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getServiceAccess().getNameAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Service__Group__1__Impl"


    // $ANTLR start "rule__Service__Group__2"
    // InternalDwrap.g:351:1: rule__Service__Group__2 : rule__Service__Group__2__Impl rule__Service__Group__3 ;
    public final void rule__Service__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:355:1: ( rule__Service__Group__2__Impl rule__Service__Group__3 )
            // InternalDwrap.g:356:2: rule__Service__Group__2__Impl rule__Service__Group__3
            {
            pushFollow(FOLLOW_4);
            rule__Service__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Service__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Service__Group__2"


    // $ANTLR start "rule__Service__Group__2__Impl"
    // InternalDwrap.g:363:1: rule__Service__Group__2__Impl : ( 'type:' ) ;
    public final void rule__Service__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:367:1: ( ( 'type:' ) )
            // InternalDwrap.g:368:1: ( 'type:' )
            {
            // InternalDwrap.g:368:1: ( 'type:' )
            // InternalDwrap.g:369:2: 'type:'
            {
             before(grammarAccess.getServiceAccess().getTypeKeyword_2()); 
            match(input,12,FOLLOW_2); 
             after(grammarAccess.getServiceAccess().getTypeKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Service__Group__2__Impl"


    // $ANTLR start "rule__Service__Group__3"
    // InternalDwrap.g:378:1: rule__Service__Group__3 : rule__Service__Group__3__Impl rule__Service__Group__4 ;
    public final void rule__Service__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:382:1: ( rule__Service__Group__3__Impl rule__Service__Group__4 )
            // InternalDwrap.g:383:2: rule__Service__Group__3__Impl rule__Service__Group__4
            {
            pushFollow(FOLLOW_6);
            rule__Service__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Service__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Service__Group__3"


    // $ANTLR start "rule__Service__Group__3__Impl"
    // InternalDwrap.g:390:1: rule__Service__Group__3__Impl : ( ( rule__Service__TypeAssignment_3 ) ) ;
    public final void rule__Service__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:394:1: ( ( ( rule__Service__TypeAssignment_3 ) ) )
            // InternalDwrap.g:395:1: ( ( rule__Service__TypeAssignment_3 ) )
            {
            // InternalDwrap.g:395:1: ( ( rule__Service__TypeAssignment_3 ) )
            // InternalDwrap.g:396:2: ( rule__Service__TypeAssignment_3 )
            {
             before(grammarAccess.getServiceAccess().getTypeAssignment_3()); 
            // InternalDwrap.g:397:2: ( rule__Service__TypeAssignment_3 )
            // InternalDwrap.g:397:3: rule__Service__TypeAssignment_3
            {
            pushFollow(FOLLOW_2);
            rule__Service__TypeAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getServiceAccess().getTypeAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Service__Group__3__Impl"


    // $ANTLR start "rule__Service__Group__4"
    // InternalDwrap.g:405:1: rule__Service__Group__4 : rule__Service__Group__4__Impl rule__Service__Group__5 ;
    public final void rule__Service__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:409:1: ( rule__Service__Group__4__Impl rule__Service__Group__5 )
            // InternalDwrap.g:410:2: rule__Service__Group__4__Impl rule__Service__Group__5
            {
            pushFollow(FOLLOW_6);
            rule__Service__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Service__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Service__Group__4"


    // $ANTLR start "rule__Service__Group__4__Impl"
    // InternalDwrap.g:417:1: rule__Service__Group__4__Impl : ( ( rule__Service__Group_4__0 )? ) ;
    public final void rule__Service__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:421:1: ( ( ( rule__Service__Group_4__0 )? ) )
            // InternalDwrap.g:422:1: ( ( rule__Service__Group_4__0 )? )
            {
            // InternalDwrap.g:422:1: ( ( rule__Service__Group_4__0 )? )
            // InternalDwrap.g:423:2: ( rule__Service__Group_4__0 )?
            {
             before(grammarAccess.getServiceAccess().getGroup_4()); 
            // InternalDwrap.g:424:2: ( rule__Service__Group_4__0 )?
            int alt3=2;
            int LA3_0 = input.LA(1);

            if ( (LA3_0==15) ) {
                alt3=1;
            }
            switch (alt3) {
                case 1 :
                    // InternalDwrap.g:424:3: rule__Service__Group_4__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Service__Group_4__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getServiceAccess().getGroup_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Service__Group__4__Impl"


    // $ANTLR start "rule__Service__Group__5"
    // InternalDwrap.g:432:1: rule__Service__Group__5 : rule__Service__Group__5__Impl rule__Service__Group__6 ;
    public final void rule__Service__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:436:1: ( rule__Service__Group__5__Impl rule__Service__Group__6 )
            // InternalDwrap.g:437:2: rule__Service__Group__5__Impl rule__Service__Group__6
            {
            pushFollow(FOLLOW_7);
            rule__Service__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Service__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Service__Group__5"


    // $ANTLR start "rule__Service__Group__5__Impl"
    // InternalDwrap.g:444:1: rule__Service__Group__5__Impl : ( 'exposing' ) ;
    public final void rule__Service__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:448:1: ( ( 'exposing' ) )
            // InternalDwrap.g:449:1: ( 'exposing' )
            {
            // InternalDwrap.g:449:1: ( 'exposing' )
            // InternalDwrap.g:450:2: 'exposing'
            {
             before(grammarAccess.getServiceAccess().getExposingKeyword_5()); 
            match(input,13,FOLLOW_2); 
             after(grammarAccess.getServiceAccess().getExposingKeyword_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Service__Group__5__Impl"


    // $ANTLR start "rule__Service__Group__6"
    // InternalDwrap.g:459:1: rule__Service__Group__6 : rule__Service__Group__6__Impl rule__Service__Group__7 ;
    public final void rule__Service__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:463:1: ( rule__Service__Group__6__Impl rule__Service__Group__7 )
            // InternalDwrap.g:464:2: rule__Service__Group__6__Impl rule__Service__Group__7
            {
            pushFollow(FOLLOW_8);
            rule__Service__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Service__Group__7();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Service__Group__6"


    // $ANTLR start "rule__Service__Group__6__Impl"
    // InternalDwrap.g:471:1: rule__Service__Group__6__Impl : ( 'port:' ) ;
    public final void rule__Service__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:475:1: ( ( 'port:' ) )
            // InternalDwrap.g:476:1: ( 'port:' )
            {
            // InternalDwrap.g:476:1: ( 'port:' )
            // InternalDwrap.g:477:2: 'port:'
            {
             before(grammarAccess.getServiceAccess().getPortKeyword_6()); 
            match(input,14,FOLLOW_2); 
             after(grammarAccess.getServiceAccess().getPortKeyword_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Service__Group__6__Impl"


    // $ANTLR start "rule__Service__Group__7"
    // InternalDwrap.g:486:1: rule__Service__Group__7 : rule__Service__Group__7__Impl ;
    public final void rule__Service__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:490:1: ( rule__Service__Group__7__Impl )
            // InternalDwrap.g:491:2: rule__Service__Group__7__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Service__Group__7__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Service__Group__7"


    // $ANTLR start "rule__Service__Group__7__Impl"
    // InternalDwrap.g:497:1: rule__Service__Group__7__Impl : ( ( rule__Service__PortAssignment_7 ) ) ;
    public final void rule__Service__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:501:1: ( ( ( rule__Service__PortAssignment_7 ) ) )
            // InternalDwrap.g:502:1: ( ( rule__Service__PortAssignment_7 ) )
            {
            // InternalDwrap.g:502:1: ( ( rule__Service__PortAssignment_7 ) )
            // InternalDwrap.g:503:2: ( rule__Service__PortAssignment_7 )
            {
             before(grammarAccess.getServiceAccess().getPortAssignment_7()); 
            // InternalDwrap.g:504:2: ( rule__Service__PortAssignment_7 )
            // InternalDwrap.g:504:3: rule__Service__PortAssignment_7
            {
            pushFollow(FOLLOW_2);
            rule__Service__PortAssignment_7();

            state._fsp--;


            }

             after(grammarAccess.getServiceAccess().getPortAssignment_7()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Service__Group__7__Impl"


    // $ANTLR start "rule__Service__Group_4__0"
    // InternalDwrap.g:513:1: rule__Service__Group_4__0 : rule__Service__Group_4__0__Impl rule__Service__Group_4__1 ;
    public final void rule__Service__Group_4__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:517:1: ( rule__Service__Group_4__0__Impl rule__Service__Group_4__1 )
            // InternalDwrap.g:518:2: rule__Service__Group_4__0__Impl rule__Service__Group_4__1
            {
            pushFollow(FOLLOW_9);
            rule__Service__Group_4__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Service__Group_4__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Service__Group_4__0"


    // $ANTLR start "rule__Service__Group_4__0__Impl"
    // InternalDwrap.g:525:1: rule__Service__Group_4__0__Impl : ( 'version:' ) ;
    public final void rule__Service__Group_4__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:529:1: ( ( 'version:' ) )
            // InternalDwrap.g:530:1: ( 'version:' )
            {
            // InternalDwrap.g:530:1: ( 'version:' )
            // InternalDwrap.g:531:2: 'version:'
            {
             before(grammarAccess.getServiceAccess().getVersionKeyword_4_0()); 
            match(input,15,FOLLOW_2); 
             after(grammarAccess.getServiceAccess().getVersionKeyword_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Service__Group_4__0__Impl"


    // $ANTLR start "rule__Service__Group_4__1"
    // InternalDwrap.g:540:1: rule__Service__Group_4__1 : rule__Service__Group_4__1__Impl ;
    public final void rule__Service__Group_4__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:544:1: ( rule__Service__Group_4__1__Impl )
            // InternalDwrap.g:545:2: rule__Service__Group_4__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Service__Group_4__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Service__Group_4__1"


    // $ANTLR start "rule__Service__Group_4__1__Impl"
    // InternalDwrap.g:551:1: rule__Service__Group_4__1__Impl : ( ( rule__Service__VersionAssignment_4_1 ) ) ;
    public final void rule__Service__Group_4__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:555:1: ( ( ( rule__Service__VersionAssignment_4_1 ) ) )
            // InternalDwrap.g:556:1: ( ( rule__Service__VersionAssignment_4_1 ) )
            {
            // InternalDwrap.g:556:1: ( ( rule__Service__VersionAssignment_4_1 ) )
            // InternalDwrap.g:557:2: ( rule__Service__VersionAssignment_4_1 )
            {
             before(grammarAccess.getServiceAccess().getVersionAssignment_4_1()); 
            // InternalDwrap.g:558:2: ( rule__Service__VersionAssignment_4_1 )
            // InternalDwrap.g:558:3: rule__Service__VersionAssignment_4_1
            {
            pushFollow(FOLLOW_2);
            rule__Service__VersionAssignment_4_1();

            state._fsp--;


            }

             after(grammarAccess.getServiceAccess().getVersionAssignment_4_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Service__Group_4__1__Impl"


    // $ANTLR start "rule__Dependency__Group__0"
    // InternalDwrap.g:567:1: rule__Dependency__Group__0 : rule__Dependency__Group__0__Impl rule__Dependency__Group__1 ;
    public final void rule__Dependency__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:571:1: ( rule__Dependency__Group__0__Impl rule__Dependency__Group__1 )
            // InternalDwrap.g:572:2: rule__Dependency__Group__0__Impl rule__Dependency__Group__1
            {
            pushFollow(FOLLOW_10);
            rule__Dependency__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Dependency__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Dependency__Group__0"


    // $ANTLR start "rule__Dependency__Group__0__Impl"
    // InternalDwrap.g:579:1: rule__Dependency__Group__0__Impl : ( ( rule__Dependency__SourceAssignment_0 ) ) ;
    public final void rule__Dependency__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:583:1: ( ( ( rule__Dependency__SourceAssignment_0 ) ) )
            // InternalDwrap.g:584:1: ( ( rule__Dependency__SourceAssignment_0 ) )
            {
            // InternalDwrap.g:584:1: ( ( rule__Dependency__SourceAssignment_0 ) )
            // InternalDwrap.g:585:2: ( rule__Dependency__SourceAssignment_0 )
            {
             before(grammarAccess.getDependencyAccess().getSourceAssignment_0()); 
            // InternalDwrap.g:586:2: ( rule__Dependency__SourceAssignment_0 )
            // InternalDwrap.g:586:3: rule__Dependency__SourceAssignment_0
            {
            pushFollow(FOLLOW_2);
            rule__Dependency__SourceAssignment_0();

            state._fsp--;


            }

             after(grammarAccess.getDependencyAccess().getSourceAssignment_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Dependency__Group__0__Impl"


    // $ANTLR start "rule__Dependency__Group__1"
    // InternalDwrap.g:594:1: rule__Dependency__Group__1 : rule__Dependency__Group__1__Impl rule__Dependency__Group__2 ;
    public final void rule__Dependency__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:598:1: ( rule__Dependency__Group__1__Impl rule__Dependency__Group__2 )
            // InternalDwrap.g:599:2: rule__Dependency__Group__1__Impl rule__Dependency__Group__2
            {
            pushFollow(FOLLOW_11);
            rule__Dependency__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Dependency__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Dependency__Group__1"


    // $ANTLR start "rule__Dependency__Group__1__Impl"
    // InternalDwrap.g:606:1: rule__Dependency__Group__1__Impl : ( 'depends' ) ;
    public final void rule__Dependency__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:610:1: ( ( 'depends' ) )
            // InternalDwrap.g:611:1: ( 'depends' )
            {
            // InternalDwrap.g:611:1: ( 'depends' )
            // InternalDwrap.g:612:2: 'depends'
            {
             before(grammarAccess.getDependencyAccess().getDependsKeyword_1()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getDependencyAccess().getDependsKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Dependency__Group__1__Impl"


    // $ANTLR start "rule__Dependency__Group__2"
    // InternalDwrap.g:621:1: rule__Dependency__Group__2 : rule__Dependency__Group__2__Impl rule__Dependency__Group__3 ;
    public final void rule__Dependency__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:625:1: ( rule__Dependency__Group__2__Impl rule__Dependency__Group__3 )
            // InternalDwrap.g:626:2: rule__Dependency__Group__2__Impl rule__Dependency__Group__3
            {
            pushFollow(FOLLOW_4);
            rule__Dependency__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Dependency__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Dependency__Group__2"


    // $ANTLR start "rule__Dependency__Group__2__Impl"
    // InternalDwrap.g:633:1: rule__Dependency__Group__2__Impl : ( 'on' ) ;
    public final void rule__Dependency__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:637:1: ( ( 'on' ) )
            // InternalDwrap.g:638:1: ( 'on' )
            {
            // InternalDwrap.g:638:1: ( 'on' )
            // InternalDwrap.g:639:2: 'on'
            {
             before(grammarAccess.getDependencyAccess().getOnKeyword_2()); 
            match(input,17,FOLLOW_2); 
             after(grammarAccess.getDependencyAccess().getOnKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Dependency__Group__2__Impl"


    // $ANTLR start "rule__Dependency__Group__3"
    // InternalDwrap.g:648:1: rule__Dependency__Group__3 : rule__Dependency__Group__3__Impl rule__Dependency__Group__4 ;
    public final void rule__Dependency__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:652:1: ( rule__Dependency__Group__3__Impl rule__Dependency__Group__4 )
            // InternalDwrap.g:653:2: rule__Dependency__Group__3__Impl rule__Dependency__Group__4
            {
            pushFollow(FOLLOW_12);
            rule__Dependency__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Dependency__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Dependency__Group__3"


    // $ANTLR start "rule__Dependency__Group__3__Impl"
    // InternalDwrap.g:660:1: rule__Dependency__Group__3__Impl : ( ( rule__Dependency__TargetAssignment_3 ) ) ;
    public final void rule__Dependency__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:664:1: ( ( ( rule__Dependency__TargetAssignment_3 ) ) )
            // InternalDwrap.g:665:1: ( ( rule__Dependency__TargetAssignment_3 ) )
            {
            // InternalDwrap.g:665:1: ( ( rule__Dependency__TargetAssignment_3 ) )
            // InternalDwrap.g:666:2: ( rule__Dependency__TargetAssignment_3 )
            {
             before(grammarAccess.getDependencyAccess().getTargetAssignment_3()); 
            // InternalDwrap.g:667:2: ( rule__Dependency__TargetAssignment_3 )
            // InternalDwrap.g:667:3: rule__Dependency__TargetAssignment_3
            {
            pushFollow(FOLLOW_2);
            rule__Dependency__TargetAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getDependencyAccess().getTargetAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Dependency__Group__3__Impl"


    // $ANTLR start "rule__Dependency__Group__4"
    // InternalDwrap.g:675:1: rule__Dependency__Group__4 : rule__Dependency__Group__4__Impl ;
    public final void rule__Dependency__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:679:1: ( rule__Dependency__Group__4__Impl )
            // InternalDwrap.g:680:2: rule__Dependency__Group__4__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Dependency__Group__4__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Dependency__Group__4"


    // $ANTLR start "rule__Dependency__Group__4__Impl"
    // InternalDwrap.g:686:1: rule__Dependency__Group__4__Impl : ( '.' ) ;
    public final void rule__Dependency__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:690:1: ( ( '.' ) )
            // InternalDwrap.g:691:1: ( '.' )
            {
            // InternalDwrap.g:691:1: ( '.' )
            // InternalDwrap.g:692:2: '.'
            {
             before(grammarAccess.getDependencyAccess().getFullStopKeyword_4()); 
            match(input,18,FOLLOW_2); 
             after(grammarAccess.getDependencyAccess().getFullStopKeyword_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Dependency__Group__4__Impl"


    // $ANTLR start "rule__Mapping__Group__0"
    // InternalDwrap.g:702:1: rule__Mapping__Group__0 : rule__Mapping__Group__0__Impl rule__Mapping__Group__1 ;
    public final void rule__Mapping__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:706:1: ( rule__Mapping__Group__0__Impl rule__Mapping__Group__1 )
            // InternalDwrap.g:707:2: rule__Mapping__Group__0__Impl rule__Mapping__Group__1
            {
            pushFollow(FOLLOW_13);
            rule__Mapping__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Mapping__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Mapping__Group__0"


    // $ANTLR start "rule__Mapping__Group__0__Impl"
    // InternalDwrap.g:714:1: rule__Mapping__Group__0__Impl : ( ( rule__Mapping__ServiceAssignment_0 ) ) ;
    public final void rule__Mapping__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:718:1: ( ( ( rule__Mapping__ServiceAssignment_0 ) ) )
            // InternalDwrap.g:719:1: ( ( rule__Mapping__ServiceAssignment_0 ) )
            {
            // InternalDwrap.g:719:1: ( ( rule__Mapping__ServiceAssignment_0 ) )
            // InternalDwrap.g:720:2: ( rule__Mapping__ServiceAssignment_0 )
            {
             before(grammarAccess.getMappingAccess().getServiceAssignment_0()); 
            // InternalDwrap.g:721:2: ( rule__Mapping__ServiceAssignment_0 )
            // InternalDwrap.g:721:3: rule__Mapping__ServiceAssignment_0
            {
            pushFollow(FOLLOW_2);
            rule__Mapping__ServiceAssignment_0();

            state._fsp--;


            }

             after(grammarAccess.getMappingAccess().getServiceAssignment_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Mapping__Group__0__Impl"


    // $ANTLR start "rule__Mapping__Group__1"
    // InternalDwrap.g:729:1: rule__Mapping__Group__1 : rule__Mapping__Group__1__Impl rule__Mapping__Group__2 ;
    public final void rule__Mapping__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:733:1: ( rule__Mapping__Group__1__Impl rule__Mapping__Group__2 )
            // InternalDwrap.g:734:2: rule__Mapping__Group__1__Impl rule__Mapping__Group__2
            {
            pushFollow(FOLLOW_14);
            rule__Mapping__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Mapping__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Mapping__Group__1"


    // $ANTLR start "rule__Mapping__Group__1__Impl"
    // InternalDwrap.g:741:1: rule__Mapping__Group__1__Impl : ( 'maps' ) ;
    public final void rule__Mapping__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:745:1: ( ( 'maps' ) )
            // InternalDwrap.g:746:1: ( 'maps' )
            {
            // InternalDwrap.g:746:1: ( 'maps' )
            // InternalDwrap.g:747:2: 'maps'
            {
             before(grammarAccess.getMappingAccess().getMapsKeyword_1()); 
            match(input,19,FOLLOW_2); 
             after(grammarAccess.getMappingAccess().getMapsKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Mapping__Group__1__Impl"


    // $ANTLR start "rule__Mapping__Group__2"
    // InternalDwrap.g:756:1: rule__Mapping__Group__2 : rule__Mapping__Group__2__Impl rule__Mapping__Group__3 ;
    public final void rule__Mapping__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:760:1: ( rule__Mapping__Group__2__Impl rule__Mapping__Group__3 )
            // InternalDwrap.g:761:2: rule__Mapping__Group__2__Impl rule__Mapping__Group__3
            {
            pushFollow(FOLLOW_15);
            rule__Mapping__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Mapping__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Mapping__Group__2"


    // $ANTLR start "rule__Mapping__Group__2__Impl"
    // InternalDwrap.g:768:1: rule__Mapping__Group__2__Impl : ( 'to' ) ;
    public final void rule__Mapping__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:772:1: ( ( 'to' ) )
            // InternalDwrap.g:773:1: ( 'to' )
            {
            // InternalDwrap.g:773:1: ( 'to' )
            // InternalDwrap.g:774:2: 'to'
            {
             before(grammarAccess.getMappingAccess().getToKeyword_2()); 
            match(input,20,FOLLOW_2); 
             after(grammarAccess.getMappingAccess().getToKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Mapping__Group__2__Impl"


    // $ANTLR start "rule__Mapping__Group__3"
    // InternalDwrap.g:783:1: rule__Mapping__Group__3 : rule__Mapping__Group__3__Impl rule__Mapping__Group__4 ;
    public final void rule__Mapping__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:787:1: ( rule__Mapping__Group__3__Impl rule__Mapping__Group__4 )
            // InternalDwrap.g:788:2: rule__Mapping__Group__3__Impl rule__Mapping__Group__4
            {
            pushFollow(FOLLOW_16);
            rule__Mapping__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Mapping__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Mapping__Group__3"


    // $ANTLR start "rule__Mapping__Group__3__Impl"
    // InternalDwrap.g:795:1: rule__Mapping__Group__3__Impl : ( 'host' ) ;
    public final void rule__Mapping__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:799:1: ( ( 'host' ) )
            // InternalDwrap.g:800:1: ( 'host' )
            {
            // InternalDwrap.g:800:1: ( 'host' )
            // InternalDwrap.g:801:2: 'host'
            {
             before(grammarAccess.getMappingAccess().getHostKeyword_3()); 
            match(input,21,FOLLOW_2); 
             after(grammarAccess.getMappingAccess().getHostKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Mapping__Group__3__Impl"


    // $ANTLR start "rule__Mapping__Group__4"
    // InternalDwrap.g:810:1: rule__Mapping__Group__4 : rule__Mapping__Group__4__Impl rule__Mapping__Group__5 ;
    public final void rule__Mapping__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:814:1: ( rule__Mapping__Group__4__Impl rule__Mapping__Group__5 )
            // InternalDwrap.g:815:2: rule__Mapping__Group__4__Impl rule__Mapping__Group__5
            {
            pushFollow(FOLLOW_8);
            rule__Mapping__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Mapping__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Mapping__Group__4"


    // $ANTLR start "rule__Mapping__Group__4__Impl"
    // InternalDwrap.g:822:1: rule__Mapping__Group__4__Impl : ( 'port' ) ;
    public final void rule__Mapping__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:826:1: ( ( 'port' ) )
            // InternalDwrap.g:827:1: ( 'port' )
            {
            // InternalDwrap.g:827:1: ( 'port' )
            // InternalDwrap.g:828:2: 'port'
            {
             before(grammarAccess.getMappingAccess().getPortKeyword_4()); 
            match(input,22,FOLLOW_2); 
             after(grammarAccess.getMappingAccess().getPortKeyword_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Mapping__Group__4__Impl"


    // $ANTLR start "rule__Mapping__Group__5"
    // InternalDwrap.g:837:1: rule__Mapping__Group__5 : rule__Mapping__Group__5__Impl ;
    public final void rule__Mapping__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:841:1: ( rule__Mapping__Group__5__Impl )
            // InternalDwrap.g:842:2: rule__Mapping__Group__5__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Mapping__Group__5__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Mapping__Group__5"


    // $ANTLR start "rule__Mapping__Group__5__Impl"
    // InternalDwrap.g:848:1: rule__Mapping__Group__5__Impl : ( ( rule__Mapping__HostPortAssignment_5 ) ) ;
    public final void rule__Mapping__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:852:1: ( ( ( rule__Mapping__HostPortAssignment_5 ) ) )
            // InternalDwrap.g:853:1: ( ( rule__Mapping__HostPortAssignment_5 ) )
            {
            // InternalDwrap.g:853:1: ( ( rule__Mapping__HostPortAssignment_5 ) )
            // InternalDwrap.g:854:2: ( rule__Mapping__HostPortAssignment_5 )
            {
             before(grammarAccess.getMappingAccess().getHostPortAssignment_5()); 
            // InternalDwrap.g:855:2: ( rule__Mapping__HostPortAssignment_5 )
            // InternalDwrap.g:855:3: rule__Mapping__HostPortAssignment_5
            {
            pushFollow(FOLLOW_2);
            rule__Mapping__HostPortAssignment_5();

            state._fsp--;


            }

             after(grammarAccess.getMappingAccess().getHostPortAssignment_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Mapping__Group__5__Impl"


    // $ANTLR start "rule__EnvironmentVariable__Group__0"
    // InternalDwrap.g:864:1: rule__EnvironmentVariable__Group__0 : rule__EnvironmentVariable__Group__0__Impl rule__EnvironmentVariable__Group__1 ;
    public final void rule__EnvironmentVariable__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:868:1: ( rule__EnvironmentVariable__Group__0__Impl rule__EnvironmentVariable__Group__1 )
            // InternalDwrap.g:869:2: rule__EnvironmentVariable__Group__0__Impl rule__EnvironmentVariable__Group__1
            {
            pushFollow(FOLLOW_17);
            rule__EnvironmentVariable__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EnvironmentVariable__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EnvironmentVariable__Group__0"


    // $ANTLR start "rule__EnvironmentVariable__Group__0__Impl"
    // InternalDwrap.g:876:1: rule__EnvironmentVariable__Group__0__Impl : ( ( rule__EnvironmentVariable__ServiceAssignment_0 ) ) ;
    public final void rule__EnvironmentVariable__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:880:1: ( ( ( rule__EnvironmentVariable__ServiceAssignment_0 ) ) )
            // InternalDwrap.g:881:1: ( ( rule__EnvironmentVariable__ServiceAssignment_0 ) )
            {
            // InternalDwrap.g:881:1: ( ( rule__EnvironmentVariable__ServiceAssignment_0 ) )
            // InternalDwrap.g:882:2: ( rule__EnvironmentVariable__ServiceAssignment_0 )
            {
             before(grammarAccess.getEnvironmentVariableAccess().getServiceAssignment_0()); 
            // InternalDwrap.g:883:2: ( rule__EnvironmentVariable__ServiceAssignment_0 )
            // InternalDwrap.g:883:3: rule__EnvironmentVariable__ServiceAssignment_0
            {
            pushFollow(FOLLOW_2);
            rule__EnvironmentVariable__ServiceAssignment_0();

            state._fsp--;


            }

             after(grammarAccess.getEnvironmentVariableAccess().getServiceAssignment_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EnvironmentVariable__Group__0__Impl"


    // $ANTLR start "rule__EnvironmentVariable__Group__1"
    // InternalDwrap.g:891:1: rule__EnvironmentVariable__Group__1 : rule__EnvironmentVariable__Group__1__Impl rule__EnvironmentVariable__Group__2 ;
    public final void rule__EnvironmentVariable__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:895:1: ( rule__EnvironmentVariable__Group__1__Impl rule__EnvironmentVariable__Group__2 )
            // InternalDwrap.g:896:2: rule__EnvironmentVariable__Group__1__Impl rule__EnvironmentVariable__Group__2
            {
            pushFollow(FOLLOW_4);
            rule__EnvironmentVariable__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EnvironmentVariable__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EnvironmentVariable__Group__1"


    // $ANTLR start "rule__EnvironmentVariable__Group__1__Impl"
    // InternalDwrap.g:903:1: rule__EnvironmentVariable__Group__1__Impl : ( 'env' ) ;
    public final void rule__EnvironmentVariable__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:907:1: ( ( 'env' ) )
            // InternalDwrap.g:908:1: ( 'env' )
            {
            // InternalDwrap.g:908:1: ( 'env' )
            // InternalDwrap.g:909:2: 'env'
            {
             before(grammarAccess.getEnvironmentVariableAccess().getEnvKeyword_1()); 
            match(input,23,FOLLOW_2); 
             after(grammarAccess.getEnvironmentVariableAccess().getEnvKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EnvironmentVariable__Group__1__Impl"


    // $ANTLR start "rule__EnvironmentVariable__Group__2"
    // InternalDwrap.g:918:1: rule__EnvironmentVariable__Group__2 : rule__EnvironmentVariable__Group__2__Impl rule__EnvironmentVariable__Group__3 ;
    public final void rule__EnvironmentVariable__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:922:1: ( rule__EnvironmentVariable__Group__2__Impl rule__EnvironmentVariable__Group__3 )
            // InternalDwrap.g:923:2: rule__EnvironmentVariable__Group__2__Impl rule__EnvironmentVariable__Group__3
            {
            pushFollow(FOLLOW_18);
            rule__EnvironmentVariable__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EnvironmentVariable__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EnvironmentVariable__Group__2"


    // $ANTLR start "rule__EnvironmentVariable__Group__2__Impl"
    // InternalDwrap.g:930:1: rule__EnvironmentVariable__Group__2__Impl : ( ( rule__EnvironmentVariable__KeyAssignment_2 ) ) ;
    public final void rule__EnvironmentVariable__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:934:1: ( ( ( rule__EnvironmentVariable__KeyAssignment_2 ) ) )
            // InternalDwrap.g:935:1: ( ( rule__EnvironmentVariable__KeyAssignment_2 ) )
            {
            // InternalDwrap.g:935:1: ( ( rule__EnvironmentVariable__KeyAssignment_2 ) )
            // InternalDwrap.g:936:2: ( rule__EnvironmentVariable__KeyAssignment_2 )
            {
             before(grammarAccess.getEnvironmentVariableAccess().getKeyAssignment_2()); 
            // InternalDwrap.g:937:2: ( rule__EnvironmentVariable__KeyAssignment_2 )
            // InternalDwrap.g:937:3: rule__EnvironmentVariable__KeyAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__EnvironmentVariable__KeyAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getEnvironmentVariableAccess().getKeyAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EnvironmentVariable__Group__2__Impl"


    // $ANTLR start "rule__EnvironmentVariable__Group__3"
    // InternalDwrap.g:945:1: rule__EnvironmentVariable__Group__3 : rule__EnvironmentVariable__Group__3__Impl rule__EnvironmentVariable__Group__4 ;
    public final void rule__EnvironmentVariable__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:949:1: ( rule__EnvironmentVariable__Group__3__Impl rule__EnvironmentVariable__Group__4 )
            // InternalDwrap.g:950:2: rule__EnvironmentVariable__Group__3__Impl rule__EnvironmentVariable__Group__4
            {
            pushFollow(FOLLOW_9);
            rule__EnvironmentVariable__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EnvironmentVariable__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EnvironmentVariable__Group__3"


    // $ANTLR start "rule__EnvironmentVariable__Group__3__Impl"
    // InternalDwrap.g:957:1: rule__EnvironmentVariable__Group__3__Impl : ( '=' ) ;
    public final void rule__EnvironmentVariable__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:961:1: ( ( '=' ) )
            // InternalDwrap.g:962:1: ( '=' )
            {
            // InternalDwrap.g:962:1: ( '=' )
            // InternalDwrap.g:963:2: '='
            {
             before(grammarAccess.getEnvironmentVariableAccess().getEqualsSignKeyword_3()); 
            match(input,24,FOLLOW_2); 
             after(grammarAccess.getEnvironmentVariableAccess().getEqualsSignKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EnvironmentVariable__Group__3__Impl"


    // $ANTLR start "rule__EnvironmentVariable__Group__4"
    // InternalDwrap.g:972:1: rule__EnvironmentVariable__Group__4 : rule__EnvironmentVariable__Group__4__Impl ;
    public final void rule__EnvironmentVariable__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:976:1: ( rule__EnvironmentVariable__Group__4__Impl )
            // InternalDwrap.g:977:2: rule__EnvironmentVariable__Group__4__Impl
            {
            pushFollow(FOLLOW_2);
            rule__EnvironmentVariable__Group__4__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EnvironmentVariable__Group__4"


    // $ANTLR start "rule__EnvironmentVariable__Group__4__Impl"
    // InternalDwrap.g:983:1: rule__EnvironmentVariable__Group__4__Impl : ( ( rule__EnvironmentVariable__ValueAssignment_4 ) ) ;
    public final void rule__EnvironmentVariable__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:987:1: ( ( ( rule__EnvironmentVariable__ValueAssignment_4 ) ) )
            // InternalDwrap.g:988:1: ( ( rule__EnvironmentVariable__ValueAssignment_4 ) )
            {
            // InternalDwrap.g:988:1: ( ( rule__EnvironmentVariable__ValueAssignment_4 ) )
            // InternalDwrap.g:989:2: ( rule__EnvironmentVariable__ValueAssignment_4 )
            {
             before(grammarAccess.getEnvironmentVariableAccess().getValueAssignment_4()); 
            // InternalDwrap.g:990:2: ( rule__EnvironmentVariable__ValueAssignment_4 )
            // InternalDwrap.g:990:3: rule__EnvironmentVariable__ValueAssignment_4
            {
            pushFollow(FOLLOW_2);
            rule__EnvironmentVariable__ValueAssignment_4();

            state._fsp--;


            }

             after(grammarAccess.getEnvironmentVariableAccess().getValueAssignment_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EnvironmentVariable__Group__4__Impl"


    // $ANTLR start "rule__Volume__Group__0"
    // InternalDwrap.g:999:1: rule__Volume__Group__0 : rule__Volume__Group__0__Impl rule__Volume__Group__1 ;
    public final void rule__Volume__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:1003:1: ( rule__Volume__Group__0__Impl rule__Volume__Group__1 )
            // InternalDwrap.g:1004:2: rule__Volume__Group__0__Impl rule__Volume__Group__1
            {
            pushFollow(FOLLOW_19);
            rule__Volume__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Volume__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Volume__Group__0"


    // $ANTLR start "rule__Volume__Group__0__Impl"
    // InternalDwrap.g:1011:1: rule__Volume__Group__0__Impl : ( ( rule__Volume__ServiceAssignment_0 ) ) ;
    public final void rule__Volume__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:1015:1: ( ( ( rule__Volume__ServiceAssignment_0 ) ) )
            // InternalDwrap.g:1016:1: ( ( rule__Volume__ServiceAssignment_0 ) )
            {
            // InternalDwrap.g:1016:1: ( ( rule__Volume__ServiceAssignment_0 ) )
            // InternalDwrap.g:1017:2: ( rule__Volume__ServiceAssignment_0 )
            {
             before(grammarAccess.getVolumeAccess().getServiceAssignment_0()); 
            // InternalDwrap.g:1018:2: ( rule__Volume__ServiceAssignment_0 )
            // InternalDwrap.g:1018:3: rule__Volume__ServiceAssignment_0
            {
            pushFollow(FOLLOW_2);
            rule__Volume__ServiceAssignment_0();

            state._fsp--;


            }

             after(grammarAccess.getVolumeAccess().getServiceAssignment_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Volume__Group__0__Impl"


    // $ANTLR start "rule__Volume__Group__1"
    // InternalDwrap.g:1026:1: rule__Volume__Group__1 : rule__Volume__Group__1__Impl rule__Volume__Group__2 ;
    public final void rule__Volume__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:1030:1: ( rule__Volume__Group__1__Impl rule__Volume__Group__2 )
            // InternalDwrap.g:1031:2: rule__Volume__Group__1__Impl rule__Volume__Group__2
            {
            pushFollow(FOLLOW_9);
            rule__Volume__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Volume__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Volume__Group__1"


    // $ANTLR start "rule__Volume__Group__1__Impl"
    // InternalDwrap.g:1038:1: rule__Volume__Group__1__Impl : ( 'mounts' ) ;
    public final void rule__Volume__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:1042:1: ( ( 'mounts' ) )
            // InternalDwrap.g:1043:1: ( 'mounts' )
            {
            // InternalDwrap.g:1043:1: ( 'mounts' )
            // InternalDwrap.g:1044:2: 'mounts'
            {
             before(grammarAccess.getVolumeAccess().getMountsKeyword_1()); 
            match(input,25,FOLLOW_2); 
             after(grammarAccess.getVolumeAccess().getMountsKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Volume__Group__1__Impl"


    // $ANTLR start "rule__Volume__Group__2"
    // InternalDwrap.g:1053:1: rule__Volume__Group__2 : rule__Volume__Group__2__Impl rule__Volume__Group__3 ;
    public final void rule__Volume__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:1057:1: ( rule__Volume__Group__2__Impl rule__Volume__Group__3 )
            // InternalDwrap.g:1058:2: rule__Volume__Group__2__Impl rule__Volume__Group__3
            {
            pushFollow(FOLLOW_14);
            rule__Volume__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Volume__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Volume__Group__2"


    // $ANTLR start "rule__Volume__Group__2__Impl"
    // InternalDwrap.g:1065:1: rule__Volume__Group__2__Impl : ( ( rule__Volume__HostPathAssignment_2 ) ) ;
    public final void rule__Volume__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:1069:1: ( ( ( rule__Volume__HostPathAssignment_2 ) ) )
            // InternalDwrap.g:1070:1: ( ( rule__Volume__HostPathAssignment_2 ) )
            {
            // InternalDwrap.g:1070:1: ( ( rule__Volume__HostPathAssignment_2 ) )
            // InternalDwrap.g:1071:2: ( rule__Volume__HostPathAssignment_2 )
            {
             before(grammarAccess.getVolumeAccess().getHostPathAssignment_2()); 
            // InternalDwrap.g:1072:2: ( rule__Volume__HostPathAssignment_2 )
            // InternalDwrap.g:1072:3: rule__Volume__HostPathAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__Volume__HostPathAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getVolumeAccess().getHostPathAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Volume__Group__2__Impl"


    // $ANTLR start "rule__Volume__Group__3"
    // InternalDwrap.g:1080:1: rule__Volume__Group__3 : rule__Volume__Group__3__Impl rule__Volume__Group__4 ;
    public final void rule__Volume__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:1084:1: ( rule__Volume__Group__3__Impl rule__Volume__Group__4 )
            // InternalDwrap.g:1085:2: rule__Volume__Group__3__Impl rule__Volume__Group__4
            {
            pushFollow(FOLLOW_9);
            rule__Volume__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Volume__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Volume__Group__3"


    // $ANTLR start "rule__Volume__Group__3__Impl"
    // InternalDwrap.g:1092:1: rule__Volume__Group__3__Impl : ( 'to' ) ;
    public final void rule__Volume__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:1096:1: ( ( 'to' ) )
            // InternalDwrap.g:1097:1: ( 'to' )
            {
            // InternalDwrap.g:1097:1: ( 'to' )
            // InternalDwrap.g:1098:2: 'to'
            {
             before(grammarAccess.getVolumeAccess().getToKeyword_3()); 
            match(input,20,FOLLOW_2); 
             after(grammarAccess.getVolumeAccess().getToKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Volume__Group__3__Impl"


    // $ANTLR start "rule__Volume__Group__4"
    // InternalDwrap.g:1107:1: rule__Volume__Group__4 : rule__Volume__Group__4__Impl ;
    public final void rule__Volume__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:1111:1: ( rule__Volume__Group__4__Impl )
            // InternalDwrap.g:1112:2: rule__Volume__Group__4__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Volume__Group__4__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Volume__Group__4"


    // $ANTLR start "rule__Volume__Group__4__Impl"
    // InternalDwrap.g:1118:1: rule__Volume__Group__4__Impl : ( ( rule__Volume__ContainerPathAssignment_4 ) ) ;
    public final void rule__Volume__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:1122:1: ( ( ( rule__Volume__ContainerPathAssignment_4 ) ) )
            // InternalDwrap.g:1123:1: ( ( rule__Volume__ContainerPathAssignment_4 ) )
            {
            // InternalDwrap.g:1123:1: ( ( rule__Volume__ContainerPathAssignment_4 ) )
            // InternalDwrap.g:1124:2: ( rule__Volume__ContainerPathAssignment_4 )
            {
             before(grammarAccess.getVolumeAccess().getContainerPathAssignment_4()); 
            // InternalDwrap.g:1125:2: ( rule__Volume__ContainerPathAssignment_4 )
            // InternalDwrap.g:1125:3: rule__Volume__ContainerPathAssignment_4
            {
            pushFollow(FOLLOW_2);
            rule__Volume__ContainerPathAssignment_4();

            state._fsp--;


            }

             after(grammarAccess.getVolumeAccess().getContainerPathAssignment_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Volume__Group__4__Impl"


    // $ANTLR start "rule__ReplicaConfig__Group__0"
    // InternalDwrap.g:1134:1: rule__ReplicaConfig__Group__0 : rule__ReplicaConfig__Group__0__Impl rule__ReplicaConfig__Group__1 ;
    public final void rule__ReplicaConfig__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:1138:1: ( rule__ReplicaConfig__Group__0__Impl rule__ReplicaConfig__Group__1 )
            // InternalDwrap.g:1139:2: rule__ReplicaConfig__Group__0__Impl rule__ReplicaConfig__Group__1
            {
            pushFollow(FOLLOW_20);
            rule__ReplicaConfig__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ReplicaConfig__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ReplicaConfig__Group__0"


    // $ANTLR start "rule__ReplicaConfig__Group__0__Impl"
    // InternalDwrap.g:1146:1: rule__ReplicaConfig__Group__0__Impl : ( ( rule__ReplicaConfig__ServiceAssignment_0 ) ) ;
    public final void rule__ReplicaConfig__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:1150:1: ( ( ( rule__ReplicaConfig__ServiceAssignment_0 ) ) )
            // InternalDwrap.g:1151:1: ( ( rule__ReplicaConfig__ServiceAssignment_0 ) )
            {
            // InternalDwrap.g:1151:1: ( ( rule__ReplicaConfig__ServiceAssignment_0 ) )
            // InternalDwrap.g:1152:2: ( rule__ReplicaConfig__ServiceAssignment_0 )
            {
             before(grammarAccess.getReplicaConfigAccess().getServiceAssignment_0()); 
            // InternalDwrap.g:1153:2: ( rule__ReplicaConfig__ServiceAssignment_0 )
            // InternalDwrap.g:1153:3: rule__ReplicaConfig__ServiceAssignment_0
            {
            pushFollow(FOLLOW_2);
            rule__ReplicaConfig__ServiceAssignment_0();

            state._fsp--;


            }

             after(grammarAccess.getReplicaConfigAccess().getServiceAssignment_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ReplicaConfig__Group__0__Impl"


    // $ANTLR start "rule__ReplicaConfig__Group__1"
    // InternalDwrap.g:1161:1: rule__ReplicaConfig__Group__1 : rule__ReplicaConfig__Group__1__Impl rule__ReplicaConfig__Group__2 ;
    public final void rule__ReplicaConfig__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:1165:1: ( rule__ReplicaConfig__Group__1__Impl rule__ReplicaConfig__Group__2 )
            // InternalDwrap.g:1166:2: rule__ReplicaConfig__Group__1__Impl rule__ReplicaConfig__Group__2
            {
            pushFollow(FOLLOW_8);
            rule__ReplicaConfig__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ReplicaConfig__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ReplicaConfig__Group__1"


    // $ANTLR start "rule__ReplicaConfig__Group__1__Impl"
    // InternalDwrap.g:1173:1: rule__ReplicaConfig__Group__1__Impl : ( 'replicas' ) ;
    public final void rule__ReplicaConfig__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:1177:1: ( ( 'replicas' ) )
            // InternalDwrap.g:1178:1: ( 'replicas' )
            {
            // InternalDwrap.g:1178:1: ( 'replicas' )
            // InternalDwrap.g:1179:2: 'replicas'
            {
             before(grammarAccess.getReplicaConfigAccess().getReplicasKeyword_1()); 
            match(input,26,FOLLOW_2); 
             after(grammarAccess.getReplicaConfigAccess().getReplicasKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ReplicaConfig__Group__1__Impl"


    // $ANTLR start "rule__ReplicaConfig__Group__2"
    // InternalDwrap.g:1188:1: rule__ReplicaConfig__Group__2 : rule__ReplicaConfig__Group__2__Impl ;
    public final void rule__ReplicaConfig__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:1192:1: ( rule__ReplicaConfig__Group__2__Impl )
            // InternalDwrap.g:1193:2: rule__ReplicaConfig__Group__2__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ReplicaConfig__Group__2__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ReplicaConfig__Group__2"


    // $ANTLR start "rule__ReplicaConfig__Group__2__Impl"
    // InternalDwrap.g:1199:1: rule__ReplicaConfig__Group__2__Impl : ( ( rule__ReplicaConfig__CountAssignment_2 ) ) ;
    public final void rule__ReplicaConfig__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:1203:1: ( ( ( rule__ReplicaConfig__CountAssignment_2 ) ) )
            // InternalDwrap.g:1204:1: ( ( rule__ReplicaConfig__CountAssignment_2 ) )
            {
            // InternalDwrap.g:1204:1: ( ( rule__ReplicaConfig__CountAssignment_2 ) )
            // InternalDwrap.g:1205:2: ( rule__ReplicaConfig__CountAssignment_2 )
            {
             before(grammarAccess.getReplicaConfigAccess().getCountAssignment_2()); 
            // InternalDwrap.g:1206:2: ( rule__ReplicaConfig__CountAssignment_2 )
            // InternalDwrap.g:1206:3: rule__ReplicaConfig__CountAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__ReplicaConfig__CountAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getReplicaConfigAccess().getCountAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ReplicaConfig__Group__2__Impl"


    // $ANTLR start "rule__Architecture__StatementsAssignment"
    // InternalDwrap.g:1215:1: rule__Architecture__StatementsAssignment : ( ruleStatement ) ;
    public final void rule__Architecture__StatementsAssignment() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:1219:1: ( ( ruleStatement ) )
            // InternalDwrap.g:1220:2: ( ruleStatement )
            {
            // InternalDwrap.g:1220:2: ( ruleStatement )
            // InternalDwrap.g:1221:3: ruleStatement
            {
             before(grammarAccess.getArchitectureAccess().getStatementsStatementParserRuleCall_0()); 
            pushFollow(FOLLOW_2);
            ruleStatement();

            state._fsp--;

             after(grammarAccess.getArchitectureAccess().getStatementsStatementParserRuleCall_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Architecture__StatementsAssignment"


    // $ANTLR start "rule__Service__NameAssignment_1"
    // InternalDwrap.g:1230:1: rule__Service__NameAssignment_1 : ( RULE_ID ) ;
    public final void rule__Service__NameAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:1234:1: ( ( RULE_ID ) )
            // InternalDwrap.g:1235:2: ( RULE_ID )
            {
            // InternalDwrap.g:1235:2: ( RULE_ID )
            // InternalDwrap.g:1236:3: RULE_ID
            {
             before(grammarAccess.getServiceAccess().getNameIDTerminalRuleCall_1_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getServiceAccess().getNameIDTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Service__NameAssignment_1"


    // $ANTLR start "rule__Service__TypeAssignment_3"
    // InternalDwrap.g:1245:1: rule__Service__TypeAssignment_3 : ( RULE_ID ) ;
    public final void rule__Service__TypeAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:1249:1: ( ( RULE_ID ) )
            // InternalDwrap.g:1250:2: ( RULE_ID )
            {
            // InternalDwrap.g:1250:2: ( RULE_ID )
            // InternalDwrap.g:1251:3: RULE_ID
            {
             before(grammarAccess.getServiceAccess().getTypeIDTerminalRuleCall_3_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getServiceAccess().getTypeIDTerminalRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Service__TypeAssignment_3"


    // $ANTLR start "rule__Service__VersionAssignment_4_1"
    // InternalDwrap.g:1260:1: rule__Service__VersionAssignment_4_1 : ( RULE_STRING ) ;
    public final void rule__Service__VersionAssignment_4_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:1264:1: ( ( RULE_STRING ) )
            // InternalDwrap.g:1265:2: ( RULE_STRING )
            {
            // InternalDwrap.g:1265:2: ( RULE_STRING )
            // InternalDwrap.g:1266:3: RULE_STRING
            {
             before(grammarAccess.getServiceAccess().getVersionSTRINGTerminalRuleCall_4_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getServiceAccess().getVersionSTRINGTerminalRuleCall_4_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Service__VersionAssignment_4_1"


    // $ANTLR start "rule__Service__PortAssignment_7"
    // InternalDwrap.g:1275:1: rule__Service__PortAssignment_7 : ( RULE_INT ) ;
    public final void rule__Service__PortAssignment_7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:1279:1: ( ( RULE_INT ) )
            // InternalDwrap.g:1280:2: ( RULE_INT )
            {
            // InternalDwrap.g:1280:2: ( RULE_INT )
            // InternalDwrap.g:1281:3: RULE_INT
            {
             before(grammarAccess.getServiceAccess().getPortINTTerminalRuleCall_7_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getServiceAccess().getPortINTTerminalRuleCall_7_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Service__PortAssignment_7"


    // $ANTLR start "rule__Dependency__SourceAssignment_0"
    // InternalDwrap.g:1290:1: rule__Dependency__SourceAssignment_0 : ( ( RULE_ID ) ) ;
    public final void rule__Dependency__SourceAssignment_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:1294:1: ( ( ( RULE_ID ) ) )
            // InternalDwrap.g:1295:2: ( ( RULE_ID ) )
            {
            // InternalDwrap.g:1295:2: ( ( RULE_ID ) )
            // InternalDwrap.g:1296:3: ( RULE_ID )
            {
             before(grammarAccess.getDependencyAccess().getSourceServiceCrossReference_0_0()); 
            // InternalDwrap.g:1297:3: ( RULE_ID )
            // InternalDwrap.g:1298:4: RULE_ID
            {
             before(grammarAccess.getDependencyAccess().getSourceServiceIDTerminalRuleCall_0_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getDependencyAccess().getSourceServiceIDTerminalRuleCall_0_0_1()); 

            }

             after(grammarAccess.getDependencyAccess().getSourceServiceCrossReference_0_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Dependency__SourceAssignment_0"


    // $ANTLR start "rule__Dependency__TargetAssignment_3"
    // InternalDwrap.g:1309:1: rule__Dependency__TargetAssignment_3 : ( ( RULE_ID ) ) ;
    public final void rule__Dependency__TargetAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:1313:1: ( ( ( RULE_ID ) ) )
            // InternalDwrap.g:1314:2: ( ( RULE_ID ) )
            {
            // InternalDwrap.g:1314:2: ( ( RULE_ID ) )
            // InternalDwrap.g:1315:3: ( RULE_ID )
            {
             before(grammarAccess.getDependencyAccess().getTargetServiceCrossReference_3_0()); 
            // InternalDwrap.g:1316:3: ( RULE_ID )
            // InternalDwrap.g:1317:4: RULE_ID
            {
             before(grammarAccess.getDependencyAccess().getTargetServiceIDTerminalRuleCall_3_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getDependencyAccess().getTargetServiceIDTerminalRuleCall_3_0_1()); 

            }

             after(grammarAccess.getDependencyAccess().getTargetServiceCrossReference_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Dependency__TargetAssignment_3"


    // $ANTLR start "rule__Mapping__ServiceAssignment_0"
    // InternalDwrap.g:1328:1: rule__Mapping__ServiceAssignment_0 : ( ( RULE_ID ) ) ;
    public final void rule__Mapping__ServiceAssignment_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:1332:1: ( ( ( RULE_ID ) ) )
            // InternalDwrap.g:1333:2: ( ( RULE_ID ) )
            {
            // InternalDwrap.g:1333:2: ( ( RULE_ID ) )
            // InternalDwrap.g:1334:3: ( RULE_ID )
            {
             before(grammarAccess.getMappingAccess().getServiceServiceCrossReference_0_0()); 
            // InternalDwrap.g:1335:3: ( RULE_ID )
            // InternalDwrap.g:1336:4: RULE_ID
            {
             before(grammarAccess.getMappingAccess().getServiceServiceIDTerminalRuleCall_0_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getMappingAccess().getServiceServiceIDTerminalRuleCall_0_0_1()); 

            }

             after(grammarAccess.getMappingAccess().getServiceServiceCrossReference_0_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Mapping__ServiceAssignment_0"


    // $ANTLR start "rule__Mapping__HostPortAssignment_5"
    // InternalDwrap.g:1347:1: rule__Mapping__HostPortAssignment_5 : ( RULE_INT ) ;
    public final void rule__Mapping__HostPortAssignment_5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:1351:1: ( ( RULE_INT ) )
            // InternalDwrap.g:1352:2: ( RULE_INT )
            {
            // InternalDwrap.g:1352:2: ( RULE_INT )
            // InternalDwrap.g:1353:3: RULE_INT
            {
             before(grammarAccess.getMappingAccess().getHostPortINTTerminalRuleCall_5_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getMappingAccess().getHostPortINTTerminalRuleCall_5_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Mapping__HostPortAssignment_5"


    // $ANTLR start "rule__EnvironmentVariable__ServiceAssignment_0"
    // InternalDwrap.g:1362:1: rule__EnvironmentVariable__ServiceAssignment_0 : ( ( RULE_ID ) ) ;
    public final void rule__EnvironmentVariable__ServiceAssignment_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:1366:1: ( ( ( RULE_ID ) ) )
            // InternalDwrap.g:1367:2: ( ( RULE_ID ) )
            {
            // InternalDwrap.g:1367:2: ( ( RULE_ID ) )
            // InternalDwrap.g:1368:3: ( RULE_ID )
            {
             before(grammarAccess.getEnvironmentVariableAccess().getServiceServiceCrossReference_0_0()); 
            // InternalDwrap.g:1369:3: ( RULE_ID )
            // InternalDwrap.g:1370:4: RULE_ID
            {
             before(grammarAccess.getEnvironmentVariableAccess().getServiceServiceIDTerminalRuleCall_0_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getEnvironmentVariableAccess().getServiceServiceIDTerminalRuleCall_0_0_1()); 

            }

             after(grammarAccess.getEnvironmentVariableAccess().getServiceServiceCrossReference_0_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EnvironmentVariable__ServiceAssignment_0"


    // $ANTLR start "rule__EnvironmentVariable__KeyAssignment_2"
    // InternalDwrap.g:1381:1: rule__EnvironmentVariable__KeyAssignment_2 : ( RULE_ID ) ;
    public final void rule__EnvironmentVariable__KeyAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:1385:1: ( ( RULE_ID ) )
            // InternalDwrap.g:1386:2: ( RULE_ID )
            {
            // InternalDwrap.g:1386:2: ( RULE_ID )
            // InternalDwrap.g:1387:3: RULE_ID
            {
             before(grammarAccess.getEnvironmentVariableAccess().getKeyIDTerminalRuleCall_2_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getEnvironmentVariableAccess().getKeyIDTerminalRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EnvironmentVariable__KeyAssignment_2"


    // $ANTLR start "rule__EnvironmentVariable__ValueAssignment_4"
    // InternalDwrap.g:1396:1: rule__EnvironmentVariable__ValueAssignment_4 : ( RULE_STRING ) ;
    public final void rule__EnvironmentVariable__ValueAssignment_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:1400:1: ( ( RULE_STRING ) )
            // InternalDwrap.g:1401:2: ( RULE_STRING )
            {
            // InternalDwrap.g:1401:2: ( RULE_STRING )
            // InternalDwrap.g:1402:3: RULE_STRING
            {
             before(grammarAccess.getEnvironmentVariableAccess().getValueSTRINGTerminalRuleCall_4_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getEnvironmentVariableAccess().getValueSTRINGTerminalRuleCall_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EnvironmentVariable__ValueAssignment_4"


    // $ANTLR start "rule__Volume__ServiceAssignment_0"
    // InternalDwrap.g:1411:1: rule__Volume__ServiceAssignment_0 : ( ( RULE_ID ) ) ;
    public final void rule__Volume__ServiceAssignment_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:1415:1: ( ( ( RULE_ID ) ) )
            // InternalDwrap.g:1416:2: ( ( RULE_ID ) )
            {
            // InternalDwrap.g:1416:2: ( ( RULE_ID ) )
            // InternalDwrap.g:1417:3: ( RULE_ID )
            {
             before(grammarAccess.getVolumeAccess().getServiceServiceCrossReference_0_0()); 
            // InternalDwrap.g:1418:3: ( RULE_ID )
            // InternalDwrap.g:1419:4: RULE_ID
            {
             before(grammarAccess.getVolumeAccess().getServiceServiceIDTerminalRuleCall_0_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getVolumeAccess().getServiceServiceIDTerminalRuleCall_0_0_1()); 

            }

             after(grammarAccess.getVolumeAccess().getServiceServiceCrossReference_0_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Volume__ServiceAssignment_0"


    // $ANTLR start "rule__Volume__HostPathAssignment_2"
    // InternalDwrap.g:1430:1: rule__Volume__HostPathAssignment_2 : ( RULE_STRING ) ;
    public final void rule__Volume__HostPathAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:1434:1: ( ( RULE_STRING ) )
            // InternalDwrap.g:1435:2: ( RULE_STRING )
            {
            // InternalDwrap.g:1435:2: ( RULE_STRING )
            // InternalDwrap.g:1436:3: RULE_STRING
            {
             before(grammarAccess.getVolumeAccess().getHostPathSTRINGTerminalRuleCall_2_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getVolumeAccess().getHostPathSTRINGTerminalRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Volume__HostPathAssignment_2"


    // $ANTLR start "rule__Volume__ContainerPathAssignment_4"
    // InternalDwrap.g:1445:1: rule__Volume__ContainerPathAssignment_4 : ( RULE_STRING ) ;
    public final void rule__Volume__ContainerPathAssignment_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:1449:1: ( ( RULE_STRING ) )
            // InternalDwrap.g:1450:2: ( RULE_STRING )
            {
            // InternalDwrap.g:1450:2: ( RULE_STRING )
            // InternalDwrap.g:1451:3: RULE_STRING
            {
             before(grammarAccess.getVolumeAccess().getContainerPathSTRINGTerminalRuleCall_4_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getVolumeAccess().getContainerPathSTRINGTerminalRuleCall_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Volume__ContainerPathAssignment_4"


    // $ANTLR start "rule__ReplicaConfig__ServiceAssignment_0"
    // InternalDwrap.g:1460:1: rule__ReplicaConfig__ServiceAssignment_0 : ( ( RULE_ID ) ) ;
    public final void rule__ReplicaConfig__ServiceAssignment_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:1464:1: ( ( ( RULE_ID ) ) )
            // InternalDwrap.g:1465:2: ( ( RULE_ID ) )
            {
            // InternalDwrap.g:1465:2: ( ( RULE_ID ) )
            // InternalDwrap.g:1466:3: ( RULE_ID )
            {
             before(grammarAccess.getReplicaConfigAccess().getServiceServiceCrossReference_0_0()); 
            // InternalDwrap.g:1467:3: ( RULE_ID )
            // InternalDwrap.g:1468:4: RULE_ID
            {
             before(grammarAccess.getReplicaConfigAccess().getServiceServiceIDTerminalRuleCall_0_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getReplicaConfigAccess().getServiceServiceIDTerminalRuleCall_0_0_1()); 

            }

             after(grammarAccess.getReplicaConfigAccess().getServiceServiceCrossReference_0_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ReplicaConfig__ServiceAssignment_0"


    // $ANTLR start "rule__ReplicaConfig__CountAssignment_2"
    // InternalDwrap.g:1479:1: rule__ReplicaConfig__CountAssignment_2 : ( RULE_INT ) ;
    public final void rule__ReplicaConfig__CountAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDwrap.g:1483:1: ( ( RULE_INT ) )
            // InternalDwrap.g:1484:2: ( RULE_INT )
            {
            // InternalDwrap.g:1484:2: ( RULE_INT )
            // InternalDwrap.g:1485:3: RULE_INT
            {
             before(grammarAccess.getReplicaConfigAccess().getCountINTTerminalRuleCall_2_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getReplicaConfigAccess().getCountINTTerminalRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ReplicaConfig__CountAssignment_2"

    // Delegated rules


 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000000000812L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x0000000000001000L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x000000000000A000L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000000000004000L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000000000000040L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x0000000000000020L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x0000000000010000L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0000000000020000L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x0000000000040000L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000000000080000L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000000000100000L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x0000000000200000L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x0000000000400000L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0000000000800000L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0000000001000000L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x0000000002000000L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0000000004000000L});

}