package org.jruby.ir.targets;

import org.jruby.ir.IRClosure;
import org.objectweb.asm.Handle;

public interface BlockCompiler {
    /**
     * Prepare a block for a subsequent call.
     * <p>
     * Stack required: context, self, dynamicScope
     *
     * @param handle the block body (variable-arity, IRubyObject[] args)
     * @param oneArgHandle scalar (arg0) entry of the same body, null if there is none
     */
    public abstract void prepareBlock(IRClosure closure, String parentScopeField, Handle handle, Handle oneArgHandle, String file, int line, String encodedArgumentDescriptors,
                                      org.jruby.runtime.Signature signature);

    // the scope field belongs to the method emitScope emitted, the scalar body when there is one
    static String scopeField(Handle handle, Handle oneArgHandle) {
        return (oneArgHandle != null ? oneArgHandle : handle).getName() + "_StaticScope";
    }
}
